import { Component, signal } from '@angular/core';
import { Router, RouterLink, RouterOutlet } from '@angular/router';
import { Navbar } from './components/navbar/navbar';
import { Chatboot } from './pages/chatboot/chatboot';

@Component({
  imports: [RouterOutlet, Navbar,Chatboot],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  constructor(private router:Router){}
  protected readonly title = signal('livraison-frontend');
  readonly currentYear = new Date().getFullYear();

    logoImg:string='livraison-frontend/src/assets/images/logo.jpg';
logout(){
  localStorage.removeItem('token');
  this.router.navigate(['/login']);
}
}
