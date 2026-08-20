import { Component, OnInit, OnDestroy, inject } from '@angular/core';
import { Router, RouterLink, RouterLinkActive } from '@angular/router';
import { DatePipe } from '@angular/common';
import { AuthService } from '../../../core/services/auth.service';
import { ThemeService } from '../../../core/services/theme.service';
import { NotificationInAppService } from '../../../core/services/notification-inapp.service';
import { NotificationItem } from '../../../core/models/notification.model';
import { Subscription, interval } from 'rxjs';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [RouterLink, RouterLinkActive, DatePipe],
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent implements OnInit, OnDestroy {
  authService = inject(AuthService);
  themeService = inject(ThemeService);
  private notifService = inject(NotificationInAppService);
  private router = inject(Router);

  isMobileMenuOpen: boolean = false;
  showNotificationsDropdown: boolean = false;
  unreadCount: number = 0;
  notifications: NotificationItem[] = [];

  private pollingSub?: Subscription;

  ngOnInit(): void {
    if (this.authService.isLoggedIn()) {
      this.loadNotifications();
      this.pollingSub = interval(15000).subscribe(() => {
        if (this.authService.isLoggedIn()) {
          this.loadUnreadCount();
        }
      });
    }
  }

  ngOnDestroy(): void {
    this.pollingSub?.unsubscribe();
  }

  loadNotifications(): void {
    this.notifService.getMesNotifications().subscribe({
      next: (data) => {
        this.notifications = data;
        this.unreadCount = data.filter(n => !n.lue).length;
      }
    });
  }

  loadUnreadCount(): void {
    this.notifService.getUnreadCount().subscribe({
      next: (count) => {
        this.unreadCount = count;
      }
    });
  }

  toggleNotifications(): void {
    this.showNotificationsDropdown = !this.showNotificationsDropdown;
    if (this.showNotificationsDropdown) {
      this.loadNotifications();
    }
  }

  onNotificationClick(notif: NotificationItem): void {
    if (!notif.lue) {
      this.notifService.marquerCommeLue(notif.id).subscribe({
        next: () => {
          notif.lue = true;
          this.unreadCount = this.notifications.filter(n => !n.lue).length;
        }
      });
    }
    this.showNotificationsDropdown = false;
    if (notif.lien) {
      this.router.navigateByUrl(notif.lien);
    }
  }

  marquerToutCommeLu(event: Event): void {
    event.stopPropagation();
    this.notifService.marquerToutCommeLu().subscribe({
      next: () => {
        this.notifications.forEach(n => n.lue = true);
        this.unreadCount = 0;
      }
    });
  }

  toggleMobileMenu(): void {
    this.isMobileMenuOpen = !this.isMobileMenuOpen;
  }

  closeMobileMenu(): void {
    this.isMobileMenuOpen = false;
    this.showNotificationsDropdown = false;
  }

  onLogout(): void {
    this.closeMobileMenu();
    this.authService.logout();
  }

  toggleTheme(): void {
    this.themeService.toggleTheme();
  }
}
