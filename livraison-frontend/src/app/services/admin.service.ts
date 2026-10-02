import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class AdminService {

  private readonly apiUrl = 'http://localhost:8081/admin';

  constructor(private http: HttpClient) {}

  // =====================================
  // STATISTIQUES DASHBOARD
  // =====================================

  getDashboardStats(): Observable<any> {
    return this.http.get<any>(
      `${this.apiUrl}/dashboard/stats`
    );
  }

  // =====================================
  // COMMANDES RÉCENTES
  // =====================================

  getRecentOrders(): Observable<any[]> {
    return this.http.get<any[]>(
      `${this.apiUrl}/orders/recent`
    );
  }

  // =====================================
  // TOUTES LES COMMANDES
  // =====================================

  getAllOrders(): Observable<any[]> {
    return this.http.get<any[]>(
      `${this.apiUrl}/orders`
    );
  }
}