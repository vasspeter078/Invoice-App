import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class UserService {
  
  private readonly apiUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getUsers(): Observable<any> {
    return this.http.get(`${this.apiUrl}/user/`);
  }

  getUser(id: number): Observable<any> {
    return this.http.get(`${this.apiUrl}/user/${id}`);
  }

  deleteUser(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/user/${id}`);
  }

  changeRoleOnUser(id: number, roles: string[]): Observable<any> {
    return this.http.put(`${this.apiUrl}/user/${id}`, roles);
  }

}
