import { Routes } from '@angular/router';
import { authGuard, adminGuard } from './core/auth.guard';

export const routes: Routes = [
    { path: '', loadComponent: () => import('./pages/home/home').then(m => m.Home) },
  { path: 'login', loadComponent: () => import('./pages/login/login').then(m => m.Login) },

  // Catálogo público
  { path: 'books', loadComponent: () => import('./pages/books/books').then(m => m.Books) },

  // Zona admin (protegida)
  { path: 'admin/books', canActivate: [authGuard, adminGuard],
    loadComponent: () => import('./pages/books/admin-crud.component').then(m => m.AdminBookCrudComponent) },

    { path: 'orders', loadComponent: () => import('./pages/orders/orders').then(m => m.Orders) },

    { path: 'cart', loadComponent: () => import('./pages/cart/cart').then(m => m.Cart_) },

{ path: 'register', loadComponent: () => import('./pages/register/register').then(m => m.Register) },


{ 
  path: 'admin', 
  canActivate: [authGuard, adminGuard], 
  loadComponent: () => import('./pages/admin/admin').then(m => m.Admin) },

  { path: '**', redirectTo: '' }
];