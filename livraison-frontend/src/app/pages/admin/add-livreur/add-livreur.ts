import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-add-livreur',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './add-livreur.html',
  styleUrl: './add-livreur.css'
})
export class AddLivreur {

  name = '';
  email = '';
  phone = '';
  password = '';
  confirmPassword = '';

  message = '';
  errorMsg = '';

  constructor(private http: HttpClient) {}

  addLivreur(): void {

    // Vider les anciens messages
    this.message = '';
    this.errorMsg = '';

    // Vérifier les mots de passe
    if (this.password !== this.confirmPassword) {

      this.errorMsg = 'Les mots de passe ne sont pas identiques.';

      return;
    }

    // Données envoyées au backend
    const livreur = {
      name: this.name,
      email: this.email,
      phone: this.phone,
      password: this.password
    };

    console.log('Livreur envoyé :', livreur);

    // Appel backend
    this.http
      .post(
        'http://localhost:8081/users/livreurs',
        livreur
      )
      .subscribe({

        // =========================
        // SUCCÈS
        // =========================
        next: (response) => {

          console.log('Livreur créé :', response);

          this.message = 'Livreur ajouté avec succès.';
          this.errorMsg = '';

          // Vider uniquement les champs
          // sans supprimer le message
          this.name = '';
          this.email = '';
          this.phone = '';
          this.password = '';
          this.confirmPassword = '';
        },

        // =========================
        // ERREUR
        // =========================
        error: (error) => {

          console.log('Erreur :', error);

          this.errorMsg = 'Impossible d’ajouter le livreur.';
          this.message = '';
        }

      });
  }

  // =========================
  // RÉINITIALISER
  // =========================
  resetForm(): void {

    this.name = '';
    this.email = '';
    this.phone = '';
    this.password = '';
    this.confirmPassword = '';

    this.message = '';
    this.errorMsg = '';
  }

}