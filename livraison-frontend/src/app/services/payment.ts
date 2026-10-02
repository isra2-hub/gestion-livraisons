import { HttpClient } from '@angular/common/http';
import { Injectable, Service } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class Payment {
    private apiUrl = 'http://localhost:8081/payements'; 
    constructor(private http: HttpClient) {}
createPayment( orderId: number, paymentMethod: string ): Observable<any> { 
    return this.http.post<any>( `${this.apiUrl}/${orderId}?paymentMethod=${paymentMethod}`, {} );
 }
 sendPaymentReceipt(orderId: number): Observable<void> {
  return this.http.post<void>(
    `${this.apiUrl}/order/${orderId}/receipt`,
    {}
  );
 }
 getPaymentByOrderId(orderId: number): Observable<any> {

  return this.http.get<any>(
    `${this.apiUrl}/order/${orderId}`
  );
}
paymentExists(orderId: number): Observable<boolean> {

  return this.http.get<boolean>(
    `${this.apiUrl}/order/${orderId}/exists`
  );
}
getPaymentsByLivreur(livreurId: number): Observable<any[]> {

  return this.http.get<any[]>(
    `http://localhost:8081/admin/livreurs/${livreurId}/payments`
  );

}
}
