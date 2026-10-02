import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-reset-password-livreur',
  standalone: true,
  imports: [FormsModule,CommonModule,RouterLink],
  templateUrl: './reset-password-livreur.html',
  styleUrl: './reset-password-livreur.css'
})
export class ResetPasswordLivreur {

  token = '';

  newPassword = '';
  confirmPassword = '';

  message = '';
  errorMsg = '';

  constructor(
    private http: HttpClient,
    private route: ActivatedRoute,
    private router: Router
  ) {

    // Récupérer le token présent dans l'URL
    this.route.queryParams.subscribe(params => {

      this.token = params['token'];

      console.log('Token reçu :', this.token);

    });

  }

  resetPassword(): void {

    this.message = '';
    this.errorMsg = '';

    // Vérifier les mots de passe
    if (this.newPassword !== this.confirmPassword) {

      this.errorMsg =
        'Les mots de passe ne sont pas identiques.';

      return;
    }

    // Vérifier le token
    if (!this.token) {

      this.errorMsg =
        'Token de réinitialisation manquant.';

      return;
    }

    const data = {

      token: this.token,

      newPassword: this.newPassword

    };

    console.log('Données envoyées :', data);

    this.http.post(
      'http://localhost:8081/auth/reset-password',
      data,
      {
        responseType: 'text'
      }
    )
    .subscribe({

      next: (response) => {

        console.log('SUCCESS');
        console.log('Réponse backend :', response);

        this.message =
          'Mot de passe réinitialisé avec succès.';

        this.newPassword = '';
        this.confirmPassword = '';

      },

      error: (error) => {

        console.log('ERROR');
        console.log('Erreur complète :', error);

        this.errorMsg =
          'Le lien est invalide ou expiré.';

      }

    });

  }

}