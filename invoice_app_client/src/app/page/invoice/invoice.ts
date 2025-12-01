import { Component } from '@angular/core';
import { InvoiceDto } from '../../core/dto/invoice-dto';
import { InvoiceService } from '../../core/invoice_service/invoice-service';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { DatePipe } from '@angular/common';

@Component({
  selector: 'app-invoice',
  imports: [DatePipe, RouterLink],
  templateUrl: './invoice.html',
  styleUrl: './invoice.css'
})
export class Invoice {

  invoice: InvoiceDto | null = null;

  constructor(private invoiceService: InvoiceService, private route: ActivatedRoute) {}

  ngOnInit() {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.invoiceService.getInvoice(id).subscribe({
      next: (data) => this.invoice = data
    });
  }

}
