import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-admin-livreur',
  standalone: true,
  imports: [CommonModule,RouterLink,FormsModule],
  templateUrl: './admin-livreur.html',
  styleUrl: './admin-livreur.css'
})
export class AdminLivreur implements OnInit {

  livreurs: any[] = [];
  message = '';

  constructor(
    private http: HttpClient,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.getLivreurs();
  }

  getLivreurs(): void {
    this.http.get<any[]>(
      'http://localhost:8081/users/livreurs'
    ).subscribe({
      next: (data) => {
        console.log('livreurs reçus:', data);
        this.livreurs = data;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.log('Erreur:', error);
        this.message = 'erreur';
      }
    });
  }
  voirPaiements(livreurId: number): void {
  this.router.navigate([
    '/admin/livreurs',
    livreurId,
    'payments'
  ]);
}
}