import { HttpClient } from '@angular/common/http';
import { Injectable, Service } from '@angular/core';
import { Observable } from 'rxjs';


@Injectable({
  providedIn: 'root'
})export class Evaluation {
     private apiUrl = 'http://localhost:8081/evaluations';

  constructor(private http: HttpClient) {}

  getEvaluationsByLivreur(livreurId: number): Observable<any[]> {
    return this.http.get<any[]>(
      `${this.apiUrl}/livreur/${livreurId}`
    );
  }
}
