import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

@Component({
  imports: [RouterLink,FormsModule,CommonModule],
  selector: 'app-add-order',
  styleUrl: './add-order.css',
  templateUrl: './add-order.html',
})
export class AddOrder {

  product = '';
  quantity = 1;
  pickupLocation = '';
  deliveryAddress = '';
  message='';
  errorMessage='';
  constructor(private http: HttpClient,private router:Router){}
  addOrder(){
    const order={
      product:this.product,
      quantity:this.quantity,
      pickupLocation:this.pickupLocation,
      deliveryAddress:this.deliveryAddress
    };
    this.http.post("http://localhost:8081/orders",order).subscribe({
      next:(response)=>{
        this.message="commande créé";
        this.errorMessage='';
        this.router.navigate(['/orders']);
        
      },
      error:(error)=>{
             console.log('STATUS:', error.status);
  console.log('ERROR:', error.error);

          this.errorMessage="commande invalide";
        this.message='';
      } 

    });
  }
  resetForm(){
    this.product="",
    this.pickupLocation="",
    this.deliveryAddress="",
    this.message="",
    this.errorMessage="";

  }
}
