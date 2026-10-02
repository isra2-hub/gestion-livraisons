import { DOCUMENT, isPlatformBrowser } from '@angular/common';
import { afterNextRender, computed, inject, Injectable, PLATFORM_ID, signal } from '@angular/core';

export type AppTheme = 'light' | 'dark';

const THEME_STORAGE_KEY = 'theme';

@Injectable({ providedIn: 'root' })
export class ThemeService {
  private readonly document = inject(DOCUMENT);
  private readonly platformId = inject(PLATFORM_ID);
  private readonly themeState = signal<AppTheme>('light');
  private transitionTimer: number | null = null;

  readonly theme = this.themeState.asReadonly();
  readonly isDarkMode = computed(() => this.themeState() === 'dark');

  constructor() {
    afterNextRender(() => {
      if (!isPlatformBrowser(this.platformId)) {
        return;
      }

      const theme = this.readStoredTheme();
      this.themeState.set(theme);
      this.applyTheme(theme, false);
    });
  }

  setTheme(theme: AppTheme): void {
    this.themeState.set(theme);

    if (!isPlatformBrowser(this.platformId)) {
      return;
    }

    this.applyTheme(theme, true);

    try {
      this.document.defaultView?.localStorage.setItem(THEME_STORAGE_KEY, theme);
    } catch {}
  }

  private applyTheme(theme: AppTheme, animate: boolean): void {
    if (!isPlatformBrowser(this.platformId)) {
      return;
    }

    const root = this.document.documentElement;
    const view = this.document.defaultView;

    if (animate && view) {
      if (this.transitionTimer !== null) {
        view.clearTimeout(this.transitionTimer);
      }

      root.classList.add('theme-transition');
      this.transitionTimer = view.setTimeout(() => {
        root.classList.remove('theme-transition');
        this.transitionTimer = null;
      }, 300);
    }

    root.setAttribute('data-bs-theme', theme);
    this.document.body.classList.toggle('dark-mode', theme === 'dark');
  }

  toggleTheme(): void {
    this.setTheme(this.isDarkMode() ? 'light' : 'dark');
  }

  private readStoredTheme(): AppTheme {
    if (!isPlatformBrowser(this.platformId)) {
      return 'light';
    }

    try {
      return this.document.defaultView?.localStorage.getItem(THEME_STORAGE_KEY) === 'dark'
        ? 'dark'
        : 'light';
    } catch {}

    return 'light';
  }
}