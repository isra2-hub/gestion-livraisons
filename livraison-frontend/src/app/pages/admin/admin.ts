import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  standalone: true,
  imports: [FormsModule],
  selector: 'app-admin',
  styleUrl: './admin.css',
  templateUrl: './admin.html',
})
export class Admin {

  email = '';
  password = '';

  constructor(
    private http: HttpClient,
    private router: Router
  ) {}

  login() {

    const user = {
      email: this.email,
      password: this.password,
        role: 'ADMIN'

    };

    this.http.post(
      'http://localhost:8081/auth/login',
      user,
      { responseType: 'text' }
    ).subscribe({

      next: (response) => {

        const role = this.getRoleFromToken(response);

        console.log('ROLE:', role);

        // Sauvegarder le JWT
        localStorage.setItem('token', response);

        if (role === 'ADMIN') {

          this.router.navigate(['/admin/dashboard']);

        } else if (role === 'LIVREUR') {

          this.router.navigate(['/livreur']);

        } else {

          // USER ne peut pas utiliser l'espace professionnel
          localStorage.removeItem('token');

          console.log('Accès refusé : espace professionnel');

        }
      },

      error: (error) => {
        console.log('Erreur login:', error);
      }
    });
  }

  getRoleFromToken(token: string) {

    const payload = token.split('.')[1];

    const decodedPayload = JSON.parse(
      atob(payload)
    );

    return decodedPayload.role;
  }
}