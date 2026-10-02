import {
  Component,
  OnInit,
  ChangeDetectorRef
} from '@angular/core';

import { AdminService } from '../../services/admin.service';
import { Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-admin-dashbord',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './admin-dashbord.html',
  styleUrl: './admin-dashbord.css'
})
export class AdminDashbord implements OnInit {

  // =====================================
  // STATISTIQUES COMMANDES
  // =====================================

  totalOrders = 0;
  pendingOrders = 0;
  ordersInDelivery = 0;
  deliveredOrders = 0;
confirmedOrders = 0;
assignedOrders = 0;
  // =====================================
  // STATISTIQUES UTILISATEURS
  // =====================================

  totalClients = 0;
  totalLivreurs = 0;

  // =====================================
  // STATISTIQUES PAIEMENTS
  // =====================================

  totalPayments = 0;

  // =====================================
  // COMMANDES RÉCENTES
  // =====================================

  recentOrders: any[] = [];

  constructor(
    private adminService: AdminService,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    console.log('🔥 DASHBOARD INIT');

    // =====================================
    // RÉCUPÉRER LES STATISTIQUES
    // =====================================

    this.adminService.getDashboardStats().subscribe({

      next: (data) => {

        console.log('🔥 STATS REÇUES :', data);

        // Commandes
        this.totalOrders = data.totalOrders;
        this.pendingOrders = data.pendingOrders;
        this.ordersInDelivery = data.ordersInDelivery;
        this.deliveredOrders = data.deliveredOrders;
        this.confirmedOrders = data.confirmedOrders;
        this.assignedOrders = data.assignedOrders;

        // Clients et livreurs
        this.totalClients = data.totalClients;
        this.totalLivreurs = data.totalLivreurs;

        // Paiements
        this.totalPayments = data.totalPayments;

        console.log(
          '🔥 TOTAL COMMANDES :',
          this.totalOrders
        );

        console.log(
          '🔥 TOTAL CLIENTS :',
          this.totalClients
        );

        console.log(
          '🔥 TOTAL LIVREURS :',
          this.totalLivreurs
        );

        console.log(
          '🔥 TOTAL PAIEMENTS :',
          this.totalPayments
        );

        this.cdr.detectChanges();
      },

      error: (error) => {

        console.error(
          '❌ ERREUR STATS :',
          error
        );

      }

    });


    // =====================================
    // RÉCUPÉRER LES COMMANDES RÉCENTES
    // =====================================

    this.adminService.getRecentOrders().subscribe({

      next: (data) => {

        console.log(
          '🔥 COMMANDES RÉCENTES :',
          data
        );

        this.recentOrders = data;

        this.cdr.detectChanges();
      },

      error: (error) => {

        console.error(
          '❌ ERREUR COMMANDES RÉCENTES :',
          error
        );

      }

    });

  }

  // =====================================
  // LOGOUT
  // =====================================

  logout(): void {

    localStorage.removeItem('token');

    this.router.navigate(['/login']);

  }

}