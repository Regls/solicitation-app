import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Router } from '@angular/router';
import { tap } from 'rxjs';
import { RegisterRequest } from '../../features/auth/models/register.model';

@Injectable({ providedIn: 'root' })
export class AuthService {

  private tokenUrl = 'http://localhost:8083/realms/tj_test/protocol/openid-connect/token';
  private clientId = 'tj_test_client';

  constructor(private http: HttpClient, private router: Router) {}

  login(username: string, password: string) {
    const body = new URLSearchParams({
      grant_type: 'password',
      client_id: this.clientId,
      username,
      password
    });

    const headers = new HttpHeaders({ 'Content-Type': 'application/x-www-form-urlencoded' });

    return this.http.post<any>(this.tokenUrl, body.toString(), { headers }).pipe(
      tap(response => localStorage.setItem('access_token', response.access_token))
    );
  }

  logout() {
    localStorage.removeItem('access_token');
    this.router.navigate(['/login']);
  }

  getToken(): string | null {
    return localStorage.getItem('access_token');
  }

  isLoggedIn(): boolean {
    return !!this.getToken();
  }

  private decodeToken(): any | null {
    const token = this.getToken();
    if (!token) return null;
    const payload = token.split('.')[1];
    return JSON.parse(atob(payload));
  }

  getUsername(): string {
    return this.decodeToken()?.preferred_username ?? '';
  }

  getEmail(): string {
    return this.decodeToken()?.email ?? '';
  }

  getRoles(): string[] {
    return this.decodeToken()?.realm_access?.roles ?? [];
  }

  isAdmin(): boolean {
    return this.getRoles().includes('ADMIN');
  }

  isAdv(): boolean {
    return this.getRoles().includes('ADV');
  }

  register(data: RegisterRequest) {
    return this.http.post('http://localhost:8080/api/public/register', data, { observe: 'response' });
  }
}
