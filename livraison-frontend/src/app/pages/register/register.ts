import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

@Component({
  imports: [FormsModule,CommonModule,RouterLink],
  selector: 'app-register',
  styleUrl: './register.css',
  templateUrl: './register.html',
})
export class Register {
  imagePath: string = 'assets/images/liv.jpg';
  mapImage:string='assets/images/p2.jpg';
  name = '';
email = '';
phone = '';
password = '';
message='';
errorMsg="";
//tw bch nrbtou spring boot avec angular
constructor(private http:HttpClient, private router :Router){
  
}
register(){
const user={
  name:this.name,
  email:this.email,
  phone:this.phone,
  password:this.password

};
//post vers spring boot
this.http.post('http://localhost:8081/auth/register',user).subscribe({
//si le backend repond correctement
//Donc response contient ce que le backend a renvoyé.
next:(response)=>{
  this.message = 'Inscription réussie !';
  this.errorMsg="";
        this.router.navigate(['/login']);
},
//si le backend incorrect
error: (error) => {
  console.log( error.error.error);

  this.errorMsg =   error.error.error;
  this.message = '';
}
});

}
resetForm(){
    this.name = '';
this.email = '';
  this.phone = '';
this.password = '';
}
}
