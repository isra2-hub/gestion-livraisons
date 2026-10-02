import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-admin-client',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './admin-client.html',
  styleUrl: './admin-client.css'
})
export class AdminClient implements OnInit {

  users: any[] = [];
  message = '';

  constructor(
    private http: HttpClient,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.getClients();
  }

  getClients(): void {
    this.http.get<any[]>("http://localhost:8081/users/clients").subscribe({
      next: (data) => {
        console.log('Clients reçus:', data);
        this.users = data;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.log('Erreur:', error);
        this.message = 'erreur';
      }
    });
}


// Transformer un utilisateur en livreur 
/* devenirLivreur(id: number): void { 
  this.http.put( `http://localhost:8081/users/${id}/livreur`, {} ).subscribe({
     next: () => { this.message = 'Utilisateur transformé en livreur'; 
      // Actualiser la liste 
    this.getClients();
   },
    error: (error) => { 
      
      console.log('Erreur changement rôle:', error); 
      this.message = 'Erreur lors du changement de rôle'; }
     });
     } */
  deleteUser(id: number): void {
     if (!confirm('Voulez-vous vraiment supprimer cet utilisateur ?')) {
       return; } 
    this.http.delete( `http://localhost:8081/users/${id}` ).subscribe({ 
      next: () => { console.log('Utilisateur supprimé'); 
        this.message = 'Utilisateur supprimé avec succès'; 
    // Retirer l'utilisateur directement de la liste 
  this.users = this.users.filter( user => user.id !== id );
   this.cdr.detectChanges(); 
  }, 
   error: (error) => { 
    console.log('Erreur suppression:', error); this.message = 'Erreur lors de la suppression';
   }
   });
   }
}