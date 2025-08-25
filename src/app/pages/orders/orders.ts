import { Component, inject, OnInit } from '@angular/core';
import { Order } from '../../models/order';
import { OrderService } from '../../services/order-service';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-orders',
  imports: [RouterModule,CommonModule],
  templateUrl: './orders.html',
  styleUrl: './orders.css'
})
export class Orders implements OnInit {
  private orderService = inject(OrderService);
  orders: Order[] = [];

  ngOnInit() {
    this.orderService.listOrdersByUser(1).subscribe(d => this.orders = d); // TODO: reemplazar 1 por id real del user
  }
}