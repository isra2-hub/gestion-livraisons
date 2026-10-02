import { CommonModule, isPlatformBrowser } from '@angular/common';
import {
  afterNextRender,
  ChangeDetectorRef,
  Component,
  Inject,
  PLATFORM_ID
} from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  imports: [RouterLink,CommonModule],
  selector: 'app-home',
  styleUrl: './home.css',
  templateUrl: './home.html',
})
export class Home {
  isLoggedIn = false;

  constructor(
    @Inject(PLATFORM_ID) platformId: Object,
    private readonly cdr: ChangeDetectorRef
  ) {
    afterNextRender(() => {
      if (!isPlatformBrowser(platformId)) {
        return;
      }

      try {
        this.isLoggedIn = Boolean(localStorage.getItem('token'));
      } catch {
        this.isLoggedIn = false;
      }

      this.cdr.markForCheck();
    });
  }
}
