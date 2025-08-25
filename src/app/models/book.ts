import { Categoria } from "./categoria";
import { Editorial } from "./editorial";

export interface Book {
id: number;
title: any;
  id_libro?: number;
  titulo: string;
  autor: string;
  descripcion: string;
  precio: number;
  stock: number;
  estado: string;
  imagenUrl?: string;
  id_editorial: Editorial;
  id_categoria: Categoria;
}
