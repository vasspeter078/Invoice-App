import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { jwtDecode } from 'jwt-decode';
import { Observable, tap } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthenticationService {
  private apiUrl = '/api';

  constructor(private http: HttpClient) {}

  hello(): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/user/hello`)
      .pipe(
        tap(res => {
          console.log(res);
        })
      );
  }

  login(username: string, password: string, captchaToken: string | null): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/user/login`, { username, password, captchaToken })
      .pipe(
        tap(res => {
          localStorage.setItem('jwt', res.jwt);
          localStorage.setItem('userId', res.id);
        })
      );
  }

  register(name: string, username: string, password: string, role: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/user/register`, { name, username, password, role });
  }

  getToken(): string | null {
    return localStorage.getItem('jwt');
  }

  getUserId(): string | null {
    return localStorage.getItem('userId');
  }

  getRoles(): string[] {
    const token = this.getToken();
    if (!token) {
      return [];
    }
    const decoded: any = jwtDecode(token);
    return decoded.roles || [];
  }

  isAuthenticated(): boolean {
    return this.getToken() != null;
  }

  isUser(): boolean {
    return this.getRoles().includes("USER");
  }

  isAccountant(): boolean {
    return this.getRoles().includes("ACCOUNTANT");
  }

  isAdmin(): boolean {
    return this.getRoles().includes("ADMIN");
  }

  logout(): void {
    localStorage.removeItem('jwt');
    localStorage.removeItem('userId');
  }
}

