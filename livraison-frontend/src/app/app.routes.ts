import { Routes } from '@angular/router';

import { Register } from './pages/register/register';
import { Login } from './pages/login/login';
import { Home } from './pages/home/home';
import { Contact } from './pages/contact/contact';
import { Orders } from './pages/orders/orders';
import { AddOrder } from './pages/add-order/add-order';
import { Profile } from './pages/profile/profile';
import { ForgotPassword } from './pages/forget-password/forgot-password';
import { ResetPassword } from './pages/reset-password/reset-password';

import { authGuard } from './guards/auth-guard';
import { adminGuard } from './guards/admin-guard';
import { livreurGuard } from './guards/livreur-guard';

import { Admin } from './pages/admin/admin';
import { AdminDashbord } from './pages/admin-dashbord/admin-dashbord';
import { AdminOrders } from './pages/admin-dashbord/admin-orders/admin-orders';
import { AdminClient } from './pages/admin-dashbord/admin-client/admin-client';
import { AdminLivreur } from './pages/admin-dashbord/admin-livreur/admin-livreur';

import { ProfessionnelLogin } from './pages/professional-login/professional-login';

import { LivreurDashboard } from './pages/livreur-dashboard/livreur-dashboard';

import { AddLivreur } from './pages/admin/add-livreur/add-livreur';

import { ForgotPasswordLivreur } from './forgot-password-livreur/forgot-password-livreur';
import { ResetPasswordLivreur } from './reset-password-livreur/reset-password-livreur';

import { AdminOrderDetails } from './admin-order-details/admin-order-details';
import { Notifications } from './services/notification/notification';
import { Chatboot } from './chatboot';

export const routes: Routes = [

  // =====================================
  // HOME
  // =====================================

  {
    path: '',
    component: Home
  },

  {
    path: 'contact',
    component: Contact
  },

  // =====================================
  // AUTHENTIFICATION
  // =====================================

  {
    path: 'login',
    component: Login
  },

  {
    path: 'register',
    component: Register
  },

  {
    path: 'professional-login',
    component: ProfessionnelLogin
  },

  {
    path: 'login-livreur',
    loadComponent: () =>
      import('./pages/livreur-login/livreur-login')
        .then(m => m.LivreurLogin)
  },

  // =====================================
  // UTILISATEUR
  // =====================================

  {
    path: 'orders',
    component: Orders,
    canActivate: [authGuard]
  },

  {
    path: 'orders/add',
    component: AddOrder,
    canActivate: [authGuard]
  },

  {
    path: 'profile',
    component: Profile,
    canActivate: [authGuard]
  },

  // =====================================
  // ADMIN
  // =====================================

  {
    path: 'admin',
    component: Admin,
    canActivate: [adminGuard]
  },

  {
    path: 'admin/dashboard',
    component: AdminDashbord,
    canActivate: [adminGuard]
  },

  {
    path: 'admin/orders',
    component: AdminOrders,
    canActivate: [adminGuard]
  },

  // =====================================
  // HISTORIQUE D'UNE COMMANDE
  // =====================================

  {
    path: 'admin/orders/:id/history',
    loadComponent: () =>
      import('./admin-order-history/admin-order-history')
        .then(m => m.AdminOrderHistory),
    canActivate: [adminGuard]
  },

  // =====================================
  // DETAILS D'UNE COMMANDE
  // =====================================

  {
    path: 'admin/order/:id',
    component: AdminOrderDetails,
    canActivate: [adminGuard]
  },

  // =====================================
  // CLIENTS
  // =====================================

  {
    path: 'admin/clients',
    component: AdminClient,
    canActivate: [adminGuard]
  },

  // =====================================
  // LIVREURS
  // =====================================

  {
    path: 'admin/livreurs',
    component: AdminLivreur,
    canActivate: [adminGuard]
  },

  {
    path: 'admin/livreurs/:id',
    loadComponent: () =>
      import('./admin-livreur-details/admin-livreur-details')
        .then(m => m.AdminLivreurDetails),
    canActivate: [adminGuard]
  },

  {
    path: 'admin/livreurs/:id/payments',
    loadComponent: () =>
      import('./admin-livreur-payments/admin-livreur-payments')
        .then(m => m.AdminLivreurPayments),
    canActivate: [adminGuard]
  },

  // =====================================
  // AJOUTER UN LIVREUR
  // =====================================

  {
    path: 'add/livreur',
    component: AddLivreur,
    canActivate: [authGuard]
  },

  // =====================================
  // LIVREUR
  // =====================================

  {
    path: 'livreur/dashboard',
    component: LivreurDashboard,
    canActivate: [livreurGuard]
  },

  // =====================================
  // MOT DE PASSE UTILISATEUR
  // =====================================

  {
    path: 'forgot-password',
    component: ForgotPassword
  },

  {
    path: 'reset-password',
    component: ResetPassword
  },

  // =====================================
  // MOT DE PASSE LIVREUR
  // =====================================

  {
    path: 'forgot-password-livreur',
    component: ForgotPasswordLivreur
  },
{
  path: 'chatbot',
  component: Chatboot,
  canActivate: [authGuard]
},
  {
    path: 'reset-password-livreur',
    component: ResetPasswordLivreur
  },
  {
  path: 'notifications',
  component: Notifications,
  canActivate: [authGuard]
},

  // =====================================
  // ROUTE INCONNUE
  // =====================================

  {
    path: '**',
    redirectTo: ''
  }

];