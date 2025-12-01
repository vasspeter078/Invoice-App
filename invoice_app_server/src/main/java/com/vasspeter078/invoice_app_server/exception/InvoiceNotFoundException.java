package com.vasspeter078.invoice_app_server.exception;

public class InvoiceNotFoundException extends RuntimeException {

    public InvoiceNotFoundException(Long id) {
        super("Invoice not found: " + id);
    }

}
