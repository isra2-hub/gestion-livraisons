import { Component } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  standalone: true,
  selector: 'app-professional-login',
  templateUrl: './professional-login.html',
  styleUrl: './professional-login.css'
})
export class ProfessionnelLogin {

  constructor(private router: Router) {}

  goToAdmin() {
    this.router.navigate(['/admin']);
  }

  goToLivreur() {
    this.router.navigate(['/login-livreur']);
  }

}