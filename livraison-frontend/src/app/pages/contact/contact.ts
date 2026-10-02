import { Component } from '@angular/core';

@Component({
  standalone: true,
  selector: 'app-contact',
  templateUrl: './contact.html',
  styleUrl: './contact.css'
})
export class Contact {
  readonly phoneDisplay = '+216 70 000 000';
  readonly phoneLink = '+21670000000';
  readonly email = 'contact@wassel.tn';
  readonly address = '12 avenue Habib Bourguiba, Tunis, Tunisie';
  readonly workingHours = 'Du lundi au samedi, de 08:00 à 18:00';
}
