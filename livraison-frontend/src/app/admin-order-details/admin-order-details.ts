import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import {
  ChangeDetectorRef,
  Component,
  OnInit,
  inject
} from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';

@Component({
  selector: 'app-admin-order-details',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink
  ],
  templateUrl: './admin-order-details.html',
  styleUrl: './admin-order-details.css'
})
export class AdminOrderDetails implements OnInit {

  order: any = null;

  livreurs: any[] = [];

  private cdr = inject(ChangeDetectorRef);

  constructor(
    private http: HttpClient,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {

    console.log('🔥 ADMIN ORDER DETAILS INIT');

    const id = this.route.snapshot.paramMap.get('id');

    if (id) {
      this.loadOrder(Number(id));
    }

    this.loadLivreurs();
  }

  loadOrder(id: number): void {

    this.http
      .get(`http://localhost:8081/orders/${id}`)
      .subscribe({

        next: (response) => {

          console.log('Commande :', response);

          this.order = response;

          this.cdr.detectChanges();
        },

        error: (error) => {

          console.log(
            'Erreur récupération commande :',
            error
          );

        }

      });
  }

  loadLivreurs(): void {

    console.log('➡️ loadLivreurs appelé');

    this.http
      .get<any[]>('http://localhost:8081/users/livreurs')
      .subscribe({

        next: (response) => {

          console.log(
            '📦 RESPONSE :',
            response
          );

          console.log(
            '📊 RESPONSE LENGTH :',
            response.length
          );

          this.livreurs = response;

          console.log(
            '✅ LIVREURS LENGTH :',
            this.livreurs.length
          );

          // Forcer la mise à jour de la vue
          this.cdr.detectChanges();

          console.log(
            '👀 Vue actualisée'
          );
        },

        error: (error) => {

          console.log(
            '❌ Erreur récupération livreurs :',
            error
          );

        }

      });
  }

  assignLivreur(livreurId: number): void {

    if (!this.order) {
      return;
    }

    console.log(
      '➡️ Assignation livreur :',
      livreurId
    );

    this.http
      .put(
        `http://localhost:8081/orders/${this.order.id}/assign-livreur/${livreurId}`,
        {}
      )
      .subscribe({

        next: (response) => {

          console.log(
            '✅ Livreur assigné :',
            response
          );

          this.loadOrder(this.order.id);

          alert(
            'Livreur assigné avec succès.'
          );

        },

        error: (error) => {

          console.log(
            '❌ Erreur assignation livreur :',
            error
          );

          alert(
            'Erreur lors de l’assignation du livreur.'
          );

        }

      });
  }

}