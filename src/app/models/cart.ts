import { CartItem } from "./cartitem";

export interface Cart {
  id: number;
  items: CartItem[];
  user: any;
}