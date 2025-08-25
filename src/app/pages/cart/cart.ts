import { Component, inject, OnInit } from '@angular/core';
import { RouterModule } from '@angular/router';
import { AuthService } from '../../core/auth.service';
import { Cart } from '../../models/cart';
import { CartService } from '../../services/cart-service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-cart',
  imports: [RouterModule,CommonModule],
  templateUrl: './cart.html',
  styleUrl: './cart.css'
})
export class Cart_ implements OnInit {
  private cartService = inject(CartService);
  private auth = inject(AuthService);

  cart: Cart | null = null;

  ngOnInit() {
    this.load();
  }

  load() {
    const userId = this.auth.username(); // en realidad deberías guardar el ID en el token
    this.cartService.getCart(1).subscribe(c => this.cart = c); // TODO: reemplazar 1 por id real del user
  }

  remove(itemId: number) {
    this.cartService.removeItem(1, itemId).subscribe(c => this.cart = c);
  }

  checkout() {
    // aquí usaremos OrderService después
    console.log("Generar pedido...");
  }
}