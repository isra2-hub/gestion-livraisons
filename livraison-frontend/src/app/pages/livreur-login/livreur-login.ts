import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

@Component({
  standalone: true,
  imports: [FormsModule,RouterLink],
  selector: 'app-livreur-login',
  styleUrl: './livreur-login.css',
  templateUrl: './livreur-login.html',
})
export class LivreurLogin {
email = '';
  password = '';

  constructor(
    private http: HttpClient,
    private router: Router
  ) {}

  loginLivreur() {

    const livreur = {
      email: this.email,
      password: this.password,
        role: 'LIVREUR'

    };

    this.http.post(
      'http://localhost:8081/auth/login',
      livreur,
      { responseType: 'text' }
    ).subscribe({

      next: (response) => {

        const role = this.getRoleFromToken(response);

        console.log('ROLE:', role);

        if (role === 'LIVREUR') {

          localStorage.setItem('token', response);

          this.router.navigate(['/livreur/dashboard']);

        } else {

          alert('Ce compte n’est pas un compte livreur.');
        }
      },

      error: (error) => {
        console.log('Erreur login livreur:', error);
        alert('Email ou mot de passe incorrect');
      }
    });
  }

  getRoleFromToken(token: string) {

    const payload = token.split('.')[1];

    const decodedPayload = JSON.parse(atob(payload));

    return decodedPayload.role;
  }
  
}
