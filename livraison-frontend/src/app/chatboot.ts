import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface ChatbotResponse {
  response: string;
}

@Injectable({
  providedIn: 'root'
})
export class Chatboot {

  private readonly apiUrl =
    'http://localhost:8081/chatbot';
  constructor(private http: HttpClient) {}

  sendMessage(message: string): Observable<ChatbotResponse> {
    return this.http.post<ChatbotResponse>(
      `${this.apiUrl}/message`,
      { message: message }
    );
  }
}
