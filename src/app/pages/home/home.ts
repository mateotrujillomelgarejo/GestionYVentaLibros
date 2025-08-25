import { CommonModule } from '@angular/common';
import { Component, inject } from '@angular/core';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../../core/auth.service';
import { Book } from '../../models/book';
import { BookService } from '../../services/book-service';

@Component({
  selector: 'app-home',
  imports: [RouterModule,CommonModule],
  templateUrl: './home.html',
  styleUrl: './home.css'
})
export class Home {
auth = inject(AuthService);
  private router = inject(Router);
  private bookService = inject(BookService);

  books: Book[] = [];

  ngOnInit() {
    this.bookService.getAll().subscribe({
      next: (res) => this.books = res,
      error: (err) => console.error('Error cargando libros', err)
    });
  }

  logout() {
    this.auth.logout();
    this.router.navigateByUrl('/login');
  }
}
