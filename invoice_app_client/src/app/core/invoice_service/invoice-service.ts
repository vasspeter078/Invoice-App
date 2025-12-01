import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class InvoiceService {
  
  private readonly apiUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getInvoices(): Observable<any> {
    return this.http.get(`${this.apiUrl}/invoice/`);
  }

  getInvoice(id: number): Observable<any> {
    return this.http.get(`${this.apiUrl}/invoice/${id}`);
  }

  addInvoice(customerName: string, issueDate: Date, dueDate: Date, itemName: string, comment: string, price: number): Observable<any> {
    return this.http.post(`${this.apiUrl}/invoice/`, {customerName, issueDate, dueDate, itemName, comment, price});
  }

}
