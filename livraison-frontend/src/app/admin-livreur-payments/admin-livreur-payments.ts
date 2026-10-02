import {
  CommonModule,
  isPlatformBrowser
} from '@angular/common';

import {
  ChangeDetectorRef,
  Component,
  Inject,
  OnInit,
  PLATFORM_ID
} from '@angular/core';

import {
  ActivatedRoute,
  RouterLink
} from '@angular/router';

import { Payment } from '../services/payment';

@Component({
  selector: 'app-admin-livreur-payments',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink
  ],
  templateUrl: './admin-livreur-payments.html',
  styleUrl: './admin-livreur-payments.css'
})
export class AdminLivreurPayments implements OnInit {

  livreurId!: number;

  payments: any[] = [];

  message = '';

  constructor(
    private route: ActivatedRoute,
    private paymentService: Payment,
    private cdr: ChangeDetectorRef,

    @Inject(PLATFORM_ID)
    private platformId: Object
  ) {}

  ngOnInit(): void {

    if (isPlatformBrowser(this.platformId)) {

      this.getPayments();

    }

  }

  getPayments(): void {

    this.livreurId = Number(
      this.route.snapshot.paramMap.get('id')
    );

    console.log(
      'ID LIVREUR :',
      this.livreurId
    );

    if (!this.livreurId) {

      this.message =
        'Identifiant du livreur invalide.';

      return;
    }

    this.paymentService
      .getPaymentsByLivreur(this.livreurId)
      .subscribe({

        next: (data) => {

          console.log(
            'PAIEMENTS DU LIVREUR :',
            data
          );

          this.payments = data;

          this.cdr.detectChanges();

        },

        error: (error) => {

          console.log(
            'ERREUR PAIEMENTS :',
            error
          );

          this.message =
            'Impossible de récupérer les paiements du livreur.';

        }

      });

  }

}