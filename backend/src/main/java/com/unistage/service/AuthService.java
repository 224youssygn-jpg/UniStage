package com.unistage.service;

import com.unistage.dto.*;
import com.unistage.entity.*;
import com.unistage.exception.BadRequestException;
import com.unistage.exception.ResourceNotFoundException;
import com.unistage.repository.EntrepriseRepository;
import com.unistage.repository.EtudiantRepository;
import com.unistage.repository.UtilisateurRepository;
import com.unistage.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final EtudiantRepository etudiantRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    private final AuthenticationManager authenticationManager;
    private final NotificationService notificationService;

    public AuthService(UtilisateurRepository utilisateurRepository,
                       EtudiantRepository etudiantRepository,
                       EntrepriseRepository entrepriseRepository,
                       PasswordEncoder passwordEncoder,
                       JwtTokenProvider tokenProvider,
                       AuthenticationManager authenticationManager,
                       NotificationService notificationService) {
        this.utilisateurRepository = utilisateurRepository;
        this.etudiantRepository = etudiantRepository;
        this.entrepriseRepository = entrepriseRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
        this.authenticationManager = authenticationManager;
        this.notificationService = notificationService;
    }

    @Transactional
    public String registerEtudiant(RegisterEtudiantRequest request) {
        if (utilisateurRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Un compte avec cet email existe déjà");
        }

        if (etudiantRepository.existsByMatricule(request.getMatricule())) {
            throw new BadRequestException("Un étudiant avec ce matricule existe déjà");
        }

        Utilisateur utilisateur = Utilisateur.builder()
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .email(request.getEmail())
                .motDePasse(passwordEncoder.encode(request.getMotDePasse()))
                .role(Role.ETUDIANT)
                .build();

        Etudiant etudiant = Etudiant.builder()
                .matricule(request.getMatricule())
                .ine(request.getIne())
                .filiere(request.getFiliere())
                .niveau(request.getNiveau())
                .telephone(request.getTelephone())
                .cv(request.getCv())
                .utilisateur(utilisateur)
                .build();

        etudiantRepository.save(etudiant);
        return "Compte étudiant créé avec succès";
    }

    @Transactional
    public String registerEntreprise(RegisterEntrepriseRequest request) {
        if (utilisateurRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Un compte avec cet email existe déjà");
        }

        Utilisateur utilisateur = Utilisateur.builder()
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .email(request.getEmail())
                .motDePasse(passwordEncoder.encode(request.getMotDePasse()))
                .role(Role.ENTREPRISE)
                .build();

        Entreprise entreprise = Entreprise.builder()
                .raisonSociale(request.getRaisonSociale())
                .secteurActivite(request.getSecteurActivite())
                .adresse(request.getAdresse())
                .siteWeb(request.getSiteWeb())
                .statutValidation(StatutValidation.EN_ATTENTE)
                .utilisateur(utilisateur)
                .build();

        Entreprise saved = entrepriseRepository.save(entreprise);

        // Notification in-app pour tous les administrateurs
        notificationService.notifierAdmins(
            "Nouvelle entreprise inscrite en attente de validation : " + entreprise.getRaisonSociale(),
            "/admin/entreprises"
        );

        return "Compte entreprise créé avec succès (en attente de validation)";
    }

    public AuthResponse login(AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getMotDePasse()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = tokenProvider.generateToken(authentication);

        Utilisateur utilisateur = utilisateurRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé"));

        Long specificProfileId = null;
        if (utilisateur.getRole() == Role.ETUDIANT) {
            specificProfileId = etudiantRepository.findByUtilisateur(utilisateur)
                    .map(Etudiant::getId)
                    .orElse(null);
        } else if (utilisateur.getRole() == Role.ENTREPRISE) {
            specificProfileId = entrepriseRepository.findByUtilisateur(utilisateur)
                    .map(Entreprise::getId)
                    .orElse(null);
        }

        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .id(utilisateur.getId())
                .email(utilisateur.getEmail())
                .nom(utilisateur.getNom())
                .prenom(utilisateur.getPrenom())
                .role(utilisateur.getRole())
                .specificProfileId(specificProfileId)
                .build();
    }
}
