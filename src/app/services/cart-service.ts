import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Cart } from '../models/cart';

@Injectable({ providedIn: 'root' })
export class CartService {
  private http = inject(HttpClient);
  private baseUrl = 'http://localhost:8080/api/cart';

  getCart(userId: number): Observable<Cart> {
    return this.http.get<Cart>(`${this.baseUrl}/${userId}`);
  }

  addItem(userId: number, bookId: number, quantity: number = 1): Observable<Cart> {
    return this.http.post<Cart>(`${this.baseUrl}/${userId}/add/${bookId}?quantity=${quantity}`, {});
  }

  removeItem(userId: number, itemId: number): Observable<Cart> {
    return this.http.delete<Cart>(`${this.baseUrl}/${userId}/remove/${itemId}`);
  }

  clear(userId: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${userId}/clear`);
  }
}
