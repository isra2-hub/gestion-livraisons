import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

@Component({
  imports: [FormsModule, RouterLink],
  selector: 'app-forgot-password',
  styleUrl: './forgot-password.css',
  templateUrl: './forgot-password.html',
})
export class ForgotPassword {

  email = '';

  constructor(private http: HttpClient) {}

  forgotPassword() {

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