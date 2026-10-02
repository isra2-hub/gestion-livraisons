import { CommonModule, isPlatformBrowser } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import {
  ChangeDetectorRef,
  Component,
  Inject,
  PLATFORM_ID
} from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { jwtDecode } from 'jwt-decode';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './profile.html',
  styleUrl: './profile.css'
})
export class Profile {

  name: string = '';
  email: string = '';
  role: string = '';

  formName: string = '';
  formEmail: string = '';

  editMode: boolean = false;

  constructor(
    @Inject(PLATFORM_ID) private platformId: Object,
    private http: HttpClient,
    private cdr: ChangeDetectorRef,
    private router :Router
  ) {

    if (isPlatformBrowser(this.platformId)) {

      // Récupérer le JWT
      const token = localStorage.getItem('token');

      if (token) {

        // Lire le payload du JWT
        const decoded: any = jwtDecode(token);

        // Email et rôle depuis le JWT
        this.email = decoded.sub ?? '';
        this.role = decoded.role ?? '';

        // Récupérer les informations du user depuis la DB
        this.http.get<any>('http://localhost:8081/users/me')
          .subscribe({
            next: (user) => {

              console.log('USER REÇU :', user);

              this.name = user.name ;
              this.email = user.email ;
              this.role = user.role ;

              // Remplir le formulaire avec les valeurs actuelles
              this.formName = this.name;
              this.formEmail = this.email;

              this.cdr.detectChanges();
            },

            error: (error) => {
              console.log('Erreur récupération profil :', error);
            }
          });
      }
    }
  }

  toggleEdit() {
    this.editMode = !this.editMode;

    if (this.editMode) {
      this.formName = this.name;
      this.formEmail = this.email;
    }
  }

  cancelEdit() {
    this.formName = this.name;
    this.formEmail = this.email;
    this.editMode = false;
  }

 saveProfile() {

  const data = {
    name: this.formName,
    email: this.formEmail
  };

  this.http.put<any>(
    'http://localhost:8081/users/me',
    data
  ).subscribe({
    next: (user) => {

      console.log('Profil modifié :', user);

      this.name = user.name;
      this.email = user.email;

      this.editMode = false;
      this.cdr.detectChanges();

    },

    error: (error) => {
      console.error('Erreur modification profil :', error);
    }
  });
}
}

