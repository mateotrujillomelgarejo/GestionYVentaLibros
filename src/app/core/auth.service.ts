import { inject, Injectable, signal, computed, PLATFORM_ID } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { tap } from 'rxjs';
import { isPlatformBrowser } from '@angular/common';

type Roles = 'ROLE_ADMIN'|'ROLE_USER';
interface AuthResponse { token: string; username: string; roles: Roles[]; }

@Injectable({ providedIn: 'root' })
export class AuthService {
  private http = inject(HttpClient);
  private platformId = inject(PLATFORM_ID);

  // ✅ función helper para leer de localStorage solo en navegador
  private safeGet(key: string): string | null {
    if (isPlatformBrowser(this.platformId)) {
      return localStorage.getItem(key);
    }
    return null;
  }

  private safeSet(key: string, value: string) {
    if (isPlatformBrowser(this.platformId)) {
      localStorage.setItem(key, value);
    }
  }

  private safeRemove(key: string) {
    if (isPlatformBrowser(this.platformId)) {
      localStorage.removeItem(key);
    }
  }

  // ✅ inicialización segura
  private _token = signal<string | null>(this.safeGet('token'));
  private _roles = signal<Roles[]>(JSON.parse(this.safeGet('roles') || '[]'));
  private _username = signal<string | null>(this.safeGet('username'));

  isLoggedIn = computed(() => !!this._token());
  isAdmin = computed(() => this._roles().includes('ROLE_ADMIN'));
  username = computed(() => this._username());

  login(username: string, password: string) {
    return this.http.post<AuthResponse>('http://localhost:8080/api/auth/login', { username, password })
      .pipe(
        tap(res => {
          this.safeSet('token', res.token);
          this.safeSet('roles', JSON.stringify(res.roles));
          this.safeSet('username', res.username);
          this._token.set(res.token);
          this._roles.set(res.roles);
          this._username.set(res.username);
        })
      );
  }

  register(username: string, password: string, admin = false) {
    return this.http.post<AuthResponse>('http://localhost:8080/api/auth/register', { username, password, admin });
  }

  logout() {
    this.safeRemove('token');
    this.safeRemove('roles');
    this.safeRemove('username');
    this._token.set(null);
    this._roles.set([]);
    this._username.set(null);
  }

  getRoles(): Roles[] {
    return this._roles();
  }

  getUserId(): string | null {
    const token = this._token();
    if (!token) return null;
    try {
      const payload = JSON.parse(atob(token.split('.')[1]));
      return payload.sub; // 👈 username en el JWT
    } catch {
      return null;
    }
  }
}
