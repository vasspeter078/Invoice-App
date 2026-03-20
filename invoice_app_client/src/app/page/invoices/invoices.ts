import { Component } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { InvoiceDto } from '../../core/dto/invoice-dto';
import { InvoiceService } from '../../core/invoice_service/invoice-service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-invoices',
  imports: [DecimalPipe],
  templateUrl: './invoices.html',
  styleUrl: './invoices.css'
})
export class Invoices {

    invoices: InvoiceDto[] = [];
  
    constructor(private invoiceService: InvoiceService, private router: Router) {}
  
    ngOnInit() {
      this.invoiceService.getInvoices().subscribe(data => {
        this.invoices = data;
      });
    }

    viewInvoice(id: number) {
      this.router.navigate(['/invoice', id]);
    }
  
}
