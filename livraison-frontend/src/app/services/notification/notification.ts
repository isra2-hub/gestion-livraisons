
import {
  ChangeDetectorRef,
  Component,
  Inject,
  OnInit,
  PLATFORM_ID
} from '@angular/core';

import {
  CommonModule,
  isPlatformBrowser
} from '@angular/common';

import { RouterLink } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface NotificationItem {
  id: number;
  message: string;
  date: string;
  read: boolean;
  order?: { id: number } | null;
}

@Injectable({ providedIn: 'root' })
export class NotificationService {
  private readonly apiUrl = 'http://localhost:8081/notifications';

  constructor(private readonly http: HttpClient) {}

  getMyNotifications(): Observable<NotificationItem[]> {
    return this.http.get<NotificationItem[]>(`${this.apiUrl}/me`);
  }

  getUnreadCount(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/unread-count`);
  }

  markAsRead(id: number): Observable<NotificationItem> {
    return this.http.put<NotificationItem>(`${this.apiUrl}/${id}/read`, null);
  }

  markAllAsRead(): Observable<void> {
    return this.http.put<void>(`${this.apiUrl}/read-all`, null);
  }
}


@Component({
  selector: 'app-notifications',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink
  ],
  templateUrl: './notification.html',
  styleUrl: './notification.css'
})
export class Notifications implements OnInit {

  // =====================================
  // LISTE DES NOTIFICATIONS
  // =====================================

  notifications: NotificationItem[] = [];

  // =====================================
  // NOMBRE DE NOTIFICATIONS NON LUES
  // =====================================

  unreadCount = 0;

  // =====================================
  // MESSAGE D'ERREUR
  // =====================================

  message = '';

  constructor(
    private notificationService: NotificationService,
    private cdr: ChangeDetectorRef,

    @Inject(PLATFORM_ID)
    private platformId: Object
  ) {}

  ngOnInit(): void {

    // Éviter les appels HTTP pendant le SSR
    if (isPlatformBrowser(this.platformId)) {

      this.loadNotifications();

      this.loadUnreadCount();

    }

  }

  // =====================================
  // RÉCUPÉRER LES NOTIFICATIONS
  // =====================================

  loadNotifications(): void {

    this.notificationService
      .getMyNotifications()
      .subscribe({

        next: (data) => {

          console.log(
            '🔔 NOTIFICATIONS REÇUES :',
            data
          );

          this.notifications = data;

          this.cdr.detectChanges();

        },

        error: (error) => {

          console.error(
            '❌ ERREUR NOTIFICATIONS :',
            error
          );

          this.message =
            'Impossible de récupérer les notifications.';

          this.cdr.detectChanges();

        }

      });

  }

  // =====================================
  // RÉCUPÉRER LE NOMBRE NON LU
  // =====================================

  loadUnreadCount(): void {

    this.notificationService
      .getUnreadCount()
      .subscribe({

        next: (count) => {

          console.log(
            '🔔 NOTIFICATIONS NON LUES :',
            count
          );

          this.unreadCount = count;

          this.cdr.detectChanges();

        },

        error: (error) => {

          console.error(
            '❌ ERREUR UNREAD COUNT :',
            error
          );

        }

      });

  }

  // =====================================
  // MARQUER UNE NOTIFICATION COMME LUE
  // =====================================

  markAsRead(notification: NotificationItem): void {

    if (notification.read) {
      return;
    }

    this.notificationService
      .markAsRead(notification.id)
      .subscribe({

        next: () => {

          notification.read = true;

          this.unreadCount--;

          this.cdr.detectChanges();

        },

        error: (error) => {

          console.error(
            '❌ ERREUR MARQUAGE :',
            error
          );

        }

      });

  }

  // =====================================
  // MARQUER TOUTES COMME LUES
  // =====================================

  markAllAsRead(): void {

    if (this.unreadCount === 0) {
      return;
    }

    this.notificationService
      .markAllAsRead()
      .subscribe({

        next: () => {

          this.notifications.forEach(
            notification => {
              notification.read = true;
            }
          );

          this.unreadCount = 0;

          this.cdr.detectChanges();

        },

        error: (error) => {

          console.error(
            '❌ ERREUR READ ALL :',
            error
          );

        }

      });

  }

}