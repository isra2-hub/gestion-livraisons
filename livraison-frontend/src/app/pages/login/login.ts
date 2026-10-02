import { CommonModule, isPlatformBrowser } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component, Inject, PLATFORM_ID } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

@Component({
  imports: [FormsModule, CommonModule, RouterLink],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {
  email = '';
  password = '';
  message = '';

  loginType = 'USER';

  constructor(
    private http: HttpClient,
    private router: Router,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {}

  resetForm(): void {
    this.email = '';
    this.password = '';
  }

  login(): void {
    const user = {
      email: this.email,
      password: this.password,
        role: 'USER'

    };

    this.http
      .post(
        'http://localhost:8081/auth/login',
        user,
        { responseType: 'text' }
      )
      .subscribe({
        next: (response) => {
          const token = response.trim().replace(/^"|"$/g, '');

          // localStorage existe seulement dans le navigateur
          if (isPlatformBrowser(this.platformId)) {
            localStorage.setItem('token', token);
          }

          this.message = 'login reussi';

          this.router.navigate(['/orders']).then((navigated) => {
            if (!navigated) {
              this.message = 'Impossible d ouvrir la page des commandes';
            }
          });
        },

        error: (error) => {
          console.log(error);
          this.message = 'Email ou mot de passe incorrect';
        },
      });
  }

  // Test d'une route protégée par JWT
  testProtectedRoute(): void {
    this.http
      .get('http://localhost:8081/orders')
      .subscribe({
        next: (response) => {
          console.log('Réponse :', response);
        },

        error: (error) => {
          console.log('Erreur :', error);
        },
      });
  }

  logout(): void {
    if (isPlatformBrowser(this.platformId)) {
      localStorage.removeItem('token');
    }
  }

  selectUser(): void {
    this.loginType = 'USER';
  }

  selectAdmin(): void {
    this.loginType = 'ADMIN';
  }
}
