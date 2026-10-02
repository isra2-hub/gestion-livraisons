import { CommonModule, isPlatformBrowser } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { ChangeDetectorRef, Component, Inject, OnInit, PLATFORM_ID } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';

@Component({
  imports: [CommonModule,RouterLink],
  selector: 'app-admin-livreur-details',
  styleUrl: './admin-livreur-details.css',
  templateUrl: './admin-livreur-details.html',
})
export class AdminLivreurDetails  implements OnInit {

livreur:any=null;
message='';
constructor(
  private route:ActivatedRoute,
  private http:HttpClient,
      private cdr: ChangeDetectorRef,
    @Inject(PLATFORM_ID) private platformId: Object
){}
  ngOnInit(): void {
    if(isPlatformBrowser(this.platformId)){
      this.getLivreurDetails();
    }
  }
  nombreCommandesLivrees = 0;
getLivreurDetails(): void {

  // Récupérer l'id depuis l'URL
  const id = Number(
    this.route.snapshot.paramMap.get('id')
  );

  console.log('ID LIVREUR :', id);

  if (!id) {

    this.message = 'Identifiant du livreur invalide.';

    return;
  }

  // Récupérer tous les livreurs
  this.http.get<any[]>(
    'http://localhost:8081/users/livreurs'
  ).subscribe({

    next: (data) => {

      console.log('LIVREURS REÇUS :', data);

      // Chercher le livreur correspondant à l'id
      this.livreur = data.find(
        (item) => item.id === id
      );

      console.log(
        'LIVREUR SÉLECTIONNÉ :',
        this.livreur
      );

      if (!this.livreur) {

        this.message = 'Livreur introuvable.';

        return;
      }

      // Récupérer le nombre de commandes livrées
      this.http.get<number>(
        `http://localhost:8081/orders/livreur/${id}/delivered-count`
      ).subscribe({

        next: (count) => {

          console.log(
            'Nombre de commandes livrées :',
            count
          );

          this.nombreCommandesLivrees = count;

          this.cdr.detectChanges();
        },

        error: (error) => {

          console.log(
            'Erreur nombre commandes livrées :',
            error
          );

          this.nombreCommandesLivrees = 0;
        }

      });

      this.cdr.detectChanges();
    },

    error: (error) => {

      console.log(
        'Erreur récupération livreurs :',
        error
      );

      this.message =
'Impossible de récupérer les informations du livreur.';

    }

  });
}
}
