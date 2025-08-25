import { Component, inject } from '@angular/core';
import { Router, RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../core/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [RouterModule,CommonModule, FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login {
  private auth = inject(AuthService);
  private router = inject(Router);

  username = '';
  password = '';

  submit() {
  this.auth.login(this.username, this.password).subscribe({
    next: () => {
      const roles = this.auth.getRoles();
      if (roles.includes('ROLE_ADMIN')) {
        this.router.navigateByUrl('/admin');
      } else {
        this.router.navigateByUrl('/books');
      }
    },
    error: () => alert('Usuario o contraseña incorrectos ❌')
  });
}
}

