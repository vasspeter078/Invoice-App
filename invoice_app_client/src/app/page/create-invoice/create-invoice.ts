import { Component } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { InvoiceService } from '../../core/invoice_service/invoice-service';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-create-invoice',
  imports: [ ReactiveFormsModule, RouterLink ],
  templateUrl: './create-invoice.html',
  styleUrl: './create-invoice.css'
})
export class CreateInvoice {

  createInvoiceForm: FormGroup;

  constructor(private formBuilder: FormBuilder, private invoiceService: InvoiceService, private router: Router) {
    this.createInvoiceForm = this.formBuilder.group({
      customerName: ['', Validators.required],
      issueDate: ['', Validators.required],
      dueDate: ['', Validators.required],
      itemName: ['', Validators.required],
      comment: ['', Validators.required],
      price: ['', Validators.required]
    });
  }

  onSubmit() {
    if (this.createInvoiceForm.valid) {
      const formValue = this.createInvoiceForm.value;
      this.invoiceService.addInvoice(formValue.customerName, formValue.issueDate, formValue.dueDate, formValue.itemName, formValue.comment, formValue.price).subscribe({
          next: () => {
            this.router.navigate(['/invoices']);
          },
      });
    }
  }

}
