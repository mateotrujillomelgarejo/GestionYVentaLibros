import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../../core/auth.service';


@Component({
  selector: 'app-register',
  imports: [CommonModule,FormsModule,RouterModule],
  templateUrl: './register.html',
  styleUrl: './register.css'
})

export class Register {
  private auth = inject(AuthService);
  private router = inject(Router);

  username = '';
  password = '';
  admin = false;

  submit() {
    this.auth.register(this.username, this.password, this.admin).subscribe({
      next: () => {
        alert('Usuario registrado ✅');
        this.router.navigateByUrl('/login');
      },
      error: (err) => alert('Error en registro: ' + JSON.stringify(err))
    });
  }
}