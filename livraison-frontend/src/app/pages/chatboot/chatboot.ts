import { CommonModule, isPlatformBrowser } from '@angular/common';
import { ChangeDetectorRef, Component, Inject, OnInit, PLATFORM_ID } from '@angular/core';
import { Chatboot as ChatbootService } from '../../chatboot';
import { FormsModule } from '@angular/forms';

@Component({
  imports: [CommonModule,FormsModule],
  selector: 'app-chatboot',
  styleUrl: './chatboot.css',
  templateUrl: './chatboot.html',
})

export class Chatboot implements OnInit {

  // Message écrit par l'utilisateur
  userMessage = '';
  messages:any[] = [];
   // Indique si le chatbot est en train de répondre
  loading = false;
  isOpen = false;
    constructor(
    private chatbotService: ChatbootService,
    private cdr: ChangeDetectorRef,

    @Inject(PLATFORM_ID)
    private platformId: Object
  ) {}
  ngOnInit(): void {
      if (isPlatformBrowser(this.platformId)) {

      // Message de bienvenue
      this.messages.push({
        sender: 'bot',
        text: 'Bonjour 👋 Bienvenue sur Wassel ! Comment puis-je vous aider ?'
      });

    }
  
  }
  sendMessage() {
     const message = this.userMessage.trim();

    if (!message) {
      return;
    }

    // Ajouter le message de l'utilisateur
    this.messages.push({
      sender: 'user',
      text: message
    });

    // Vider le champ
    this.userMessage = '';

    this.loading = true;

    this.chatbotService
      .sendMessage(message)
      .subscribe({

        next: (data) => {

          console.log(
            '🤖 RÉPONSE CHATBOT :',
            data
          );

          this.messages.push({
            sender: 'bot',
            text: data.response
          });

          this.loading = false;

          this.cdr.detectChanges();

        },

        error: (error) => {

          console.error(
            '❌ ERREUR CHATBOT :',
            error
          );

          this.messages.push({
            sender: 'bot',
            text: 'Désolé, une erreur est survenue. Veuillez réessayer.'
          });

          this.loading = false;

          this.cdr.detectChanges();

        }

      });
  }

  toggleChat(): void {
    this.isOpen = !this.isOpen;
  }

}
