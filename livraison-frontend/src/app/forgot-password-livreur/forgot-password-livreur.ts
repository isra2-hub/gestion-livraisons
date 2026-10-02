import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

@Component({
  imports: [FormsModule, RouterLink],
  selector: 'app-forgot-password-livreur',
  styleUrl: './forgot-password-livreur.css',
  templateUrl: './forgot-password-livreur.html',
})
export class ForgotPasswordLivreur {

  email = '';

  constructor(private http: HttpClient) {}

  forgotPasswordLivreur() {

    console.log('Email envoyé :', this.email);

    this.http.post(
      'http://localhost:8081/auth/forgot-password',
      {
        email: this.email
      },
      {
        responseType: 'text'
      }
    )
    .subscribe({

      next: (response) => {

        console.log('SUCCESS');
        console.log('Réponse backend :', response);

      },

      error: (error) => {

        console.log('ERROR');
        console.log('Status :', error.status);
        console.log('Status Text :', error.statusText);
        console.log('URL :', error.url);
        console.log('Erreur complète :', error);

      }

    });

  }
}