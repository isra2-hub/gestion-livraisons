import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  imports: [CommonModule, FormsModule],
  selector: 'app-reset-password',
  styleUrl: './reset-password.css',
  templateUrl: './reset-password.html',
})
export class ResetPassword {


  token: string = '';
    newPassword: string = '';

  confirmPassword: string = '';
//on creer variable pour stocker le token et on recuperer le token depuis url pour cela on ajoute queryParams
  constructor(private route: ActivatedRoute,private http:HttpClient,private router:Router) {

    this.route.queryParams.subscribe(params => {

      this.token = params['token'];

    });
    

  }
  resetPassword(){
    //verifier que les deux mots de passe sont identiques
    if(this.newPassword!==this.confirmPassword){
      alert("les mots de passe ne sont pas identiques");
      return;
    }
    //envoyer les donnees au backend
    this.http.post("http://localhost:8081/auth/reset-password",{
           token: this.token,
        newPassword: this.newPassword
    },
    {
    responseType: 'text'
  }).subscribe({
      next:(respnse)=>{
                alert('Mot de passe réinitialisé avec succès.');
                this.router.navigate(['/login']);
      },

      error: (error) => {

        console.error(error);

        alert('Erreur lors de la réinitialisation du mot de passe.');
      }
    });
  }
}

