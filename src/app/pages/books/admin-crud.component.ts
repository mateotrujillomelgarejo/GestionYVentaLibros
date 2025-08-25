import { Component, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { BookService } from '../../services/book-service';
import { Book } from '../../models/book';

@Component({
  selector: 'app-admin-book-crud',
  standalone: true,
  imports: [CommonModule],
  template: `
    <h2>Admin Libros</h2>
    <button (click)="load()">Refrescar</button>
    <ul>
      <li *ngFor="let b of books()">
        {{ b.title }} - {{ b.autor }}
        <button (click)="del(b.id!)">Eliminar</button>
      </li>
    </ul>
  `
})
export class AdminBookCrudComponent implements OnInit {
  private bookService = inject(BookService);
  books = signal<Book[]>([]);

  ngOnInit() { this.load(); }

  load() {
    this.bookService.getAll().subscribe(d => this.books.set(d));
  }

  del(id: number) {
    this.bookService.delete(id).subscribe(() => this.load());
  }
}
