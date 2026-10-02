import {
  afterNextRender,
  ChangeDetectorRef,
  Component,
  Inject,
  PLATFORM_ID
} from '@angular/core';

import {
  CommonModule,
  isPlatformBrowser
} from '@angular/common';

import {
  Router,
  RouterLink,
  NavigationEnd
} from '@angular/router';

import { filter } from 'rxjs';

import { ThemeService } from '../../services/theme.service';
import { NotificationService } from '../../services/notification/notification';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink
  ],
  templateUrl: './navbar.html',
  styleUrl: './navbar.css'
})
export class Navbar {

  isAuthenticated = false;

  isMenuCollapsed = true;

  // Nombre de notifications non lues
  unreadCount = 0;

  constructor(
    @Inject(PLATFORM_ID)
    private platformId: Object,

    private router: Router,
    private themeService: ThemeService,
    private notificationService: NotificationService,
    private cdr: ChangeDetectorRef
  ) {
    afterNextRender(() => {
      if (!isPlatformBrowser(this.platformId)) {
        return;
      }

      this.updateMenu();
      this.loadUnreadCount();

      this.router.events
        .pipe(
          filter(
            event => event instanceof NavigationEnd
          )
        )
        .subscribe(() => {
          this.updateMenu();
          this.closeMenu();
          this.loadUnreadCount();
        });
    });
  }

  // =====================================
  // DARK MODE
  // =====================================

  get isDarkMode(): boolean {
    return this.themeService.isDarkMode();
  }

  // =====================================
  // NOTIFICATIONS
  // =====================================

  loadUnreadCount(): void {
    if (!isPlatformBrowser(this.platformId) || !this.getStoredToken()) {
      this.unreadCount = 0;
      return;
    }

    this.notificationService
      .getUnreadCount()
      .subscribe({

        next: (count) => {
          this.unreadCount = count;
          this.cdr.detectChanges();
        },

        error: () => {
          this.unreadCount = 0;
          this.cdr.markForCheck();
        }
      });
  }

  // =====================================
  // MENU
  // =====================================

  updateMenu(): void {
    if (!isPlatformBrowser(this.platformId)) {
      return;
    }

    this.isAuthenticated = Boolean(this.getStoredToken());
    this.cdr.markForCheck();
  }

  private getStoredToken(): string | null {
    if (!isPlatformBrowser(this.platformId)) {
      return null;
    }

    try {
      return localStorage.getItem('token');
    } catch {
      return null;
    }
  }

  // =====================================
  // OUVRIR / FERMER MENU MOBILE
  // =====================================

  toggleMenu(): void {

    this.isMenuCollapsed =
      !this.isMenuCollapsed;
  }

  closeMenu(): void {

    this.isMenuCollapsed = true;
  }

  // =====================================
  // LOGOUT
  // =====================================

  logout(): void {
    if (!isPlatformBrowser(this.platformId)) {
      return;
    }

    try {
      localStorage.removeItem('token');
    } catch {}

    this.unreadCount = 0;

    this.isAuthenticated = false;

    this.closeMenu();

    this.router.navigate(['/login']);
  }

  // =====================================
  // DARK / LIGHT
  // =====================================

  toggleTheme(): void {

    this.themeService.toggleTheme();
  }
}