import { HttpClient } from '@angular/common/http';
import { Injectable, Service } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class Wallet {
  private apiUrl = 'http://localhost:8081/wallet';

  constructor(private http: HttpClient) {}

  getMyWallet(): Observable<any> {
    return this.http.get<any>(
      `${this.apiUrl}/me`
    );
  }

getMyTransactions(): Observable<any[]> {
  return this.http.get<any[]>(
    `${this.apiUrl}/transactions`
  );
}

}
