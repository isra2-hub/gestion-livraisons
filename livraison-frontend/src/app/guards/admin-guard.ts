import { inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { CanActivateFn, Router } from '@angular/router';

export const adminGuard: CanActivateFn = (route, state) => {

  const router = inject(Router);
  const platformId = inject(PLATFORM_ID);

  // Vérifier qu'on est dans le navigateur
  if (!isPlatformBrowser(platformId)) {
    return false;
  }

  // Récupérer le JWT
  const token = localStorage.getItem('token');

  if (!token) {
    router.navigate(['/admin']);
    return false;
  }

  const payload = token.split('.')[1];

  const decodedPayload = JSON.parse(
    atob(payload)
  );

  const role = decodedPayload.role;

  if (role === 'ADMIN') {
    return true;
  }

  router.navigate(['/admin']);
  return false;
};