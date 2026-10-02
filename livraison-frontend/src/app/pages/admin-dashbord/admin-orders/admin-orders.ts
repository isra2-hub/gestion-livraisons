import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { AdminService } from '../../../services/admin.service';

@Component({
  selector: 'app-admin-orders',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './admin-orders.html',
  styleUrl: './admin-orders.css'
})
export class AdminOrders implements OnInit {

  orders: any[] = [];

  constructor(
    private adminService: AdminService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    console.log('1 - composant chargé');
    console.log('orders au début :', this.orders);

    this.adminService.getAllOrders().subscribe({
      next: (data) => {

        console.log('2 - réponse backend :', data);
        console.log('3 - nombre de commandes :', data.length);

        this.orders = data;

        this.cdr.detectChanges();

        console.log('4 - orders après affectation :', this.orders);
      },

      error: (error) => {
        console.error('ERREUR COMMANDES :', error);
      }
    });

  }
}