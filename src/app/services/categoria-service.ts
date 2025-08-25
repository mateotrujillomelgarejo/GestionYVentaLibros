import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class CategoriaService {
  private http = inject(HttpClient);
  private baseUrl = 'http://localhost:8080/api/categorias';

  list() { return this.http.get<any[]>(this.baseUrl); }
}
