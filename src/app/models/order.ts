import { OrderItem } from "./orderitem";

export interface Order {
  id: number;
  total: number;
  createdAt: string;
  items: OrderItem[];
}