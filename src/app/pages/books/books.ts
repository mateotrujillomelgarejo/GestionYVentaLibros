import { Component, computed, inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { BookService } from '../../services/book-service';
import { Book } from '../../models/book';

@Component({
  selector: 'app-books',
  standalone: true,
  imports: [RouterModule, CommonModule],
  templateUrl: './books.html',
  styleUrl: './books.css'
})
export class Books implements OnInit {
  private bookService = inject(BookService);
  books = signal<Book[]>([]);
  searchTerm = signal<string>('');

  filteredBooks = computed(() =>
    this.books().filter(book =>
      book.titulo.toLowerCase().includes(this.searchTerm().toLowerCase()) ||
      book.autor.toLowerCase().includes(this.searchTerm().toLowerCase())
    )
  );

  ngOnInit() {
    this.bookService.getAll().subscribe({
      next: (data) => this.books.set(data),
      error: (err) => console.error('Error cargando libros', err)
    });
  }  
}
