import {
  CommonModule,
  DatePipe,
  isPlatformBrowser
} from '@angular/common';

import {
  Component,
  Inject,
  OnInit,
  PLATFORM_ID
} from '@angular/core';

import { HttpClient } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { OrdersService } from '../../services/orders.service';
import { Evaluation } from '../../services/evaluation';
import { Wallet } from '../../services/wallet';

@Component({
  selector: 'app-livreur-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    RouterLink,
    DatePipe
  ],
  templateUrl: './livreur-dashboard.html',
  styleUrl: './livreur-dashboard.css'
})
export class LivreurDashboard implements OnInit {

  orders: any[] = [];

  constructor(
    private http: HttpClient,
    private router: Router,
    private ordersService: OrdersService,
    @Inject(PLATFORM_ID)
    private platformId: Object,
    private walletService: Wallet,
    private evaluationService:Evaluation
  ) {}
evaluations: any[] = [];
wallet: any = null;
transactions: any[] = [];
  ngOnInit(): void {

    // On charge les commandes uniquement dans le navigateur
    if (isPlatformBrowser(this.platformId)) {
      this.loadOrders();
      this.loadUser();
      this.loadWallet();
      this.loadTransactions();
    }

  }
  loadWallet(): void {

  this.walletService.getMyWallet().subscribe({

    next: (data) => {

      console.log('WALLET DU LIVREUR :', data);

      this.wallet = data;

    },

    error: (error) => {

      console.log('ERREUR WALLET :', error);

    }

  });
}
loadUser(): void {

  this.http
    .get<any>('http://localhost:8081/users/me')
    .subscribe({

      next: (response) => {

        console.log('Utilisateur connecté :', response);

        this.user = response;
  this.loadEvaluations();

      },

      error: (error) => {

        console.log('Erreur /users/me :', error);

      }

    });

}
  loadOrders(): void {

    // Sécurité supplémentaire pour SSR
    if (!isPlatformBrowser(this.platformId)) {
      return;
    }

    this.http
      .get<any[]>(
        'http://localhost:8081/orders/livreur-orders'
      )
      .subscribe({

        next: (response) => {

          console.log(
            'Commandes du livreur :',
            response
          );

          this.orders = response;
console.log('STATUS =', response[0]?.status);
        },

        error: (error) => {

          console.log(
            'Erreur commandes livreur :',
            error
          );

        }

      });

  }


  getInDeliveryCount(): number {

    return this.orders.filter(
      order => order.status === 'IN_DELIVERY'
    ).length;

  }


  getDeliveredCount(): number {

    return this.orders.filter(
      order => order.status === 'DELIVERED'
    ).length;

  }


  updateStatus(orderId: number, status: string) {

  console.log('STATUS ENVOYÉ:', status);

  const livreurId = this.user?.id;

  if (!livreurId) {
    console.log('Identifiant du livreur introuvable');
    return;
  }

  this.ordersService.updateStatus(
    orderId,
    livreurId,
    status
  ).subscribe({
    next: (response: any) => {

      console.log('RÉPONSE BACKEND:', response);
      console.log('STATUS RETOURNÉ:', response.status);

      this.loadOrders();

    },

    error: (error: unknown) => {
      console.log('ERREUR:', error);
    }
  });
}

user: any = null;
  logout(): void {

    if (isPlatformBrowser(this.platformId)) {

      localStorage.removeItem('token');

      this.router.navigate([
        '/livreur/login'
      ]);

    }

  }
loadEvaluations(): void {

  if (!this.user?.id) {
    console.log('Identifiant du livreur introuvable');
    return;
  }

  this.evaluationService
    .getEvaluationsByLivreur(this.user.id)
    .subscribe({

      next: (response) => {

        console.log(
          'Évaluations du livreur :',
          response
        );

        this.evaluations = response;

      },

      error: (error) => {

        console.log(
          'Erreur évaluations :',
          error
        );

      }

    });
}
 showEvaluations: boolean = false;
 toggleEvaluations(): void {
  this.showEvaluations = !this.showEvaluations;
} 
loadTransactions(): void {

  this.walletService.getMyTransactions().subscribe({

    next: (data) => {

      console.log('TRANSACTIONS REÇUES :', data);

      this.transactions = data;

    },

    error: (error) => {

      console.log(
        'ERREUR TRANSACTIONS :',
        error
      );

    }

  });
}
}
