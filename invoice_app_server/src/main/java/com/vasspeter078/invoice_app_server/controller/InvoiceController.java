package com.vasspeter078.invoice_app_server.controller;

import com.vasspeter078.invoice_app_server.dto.InvoiceDto;
import com.vasspeter078.invoice_app_server.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

    private InvoiceService invoiceService;

    @Autowired
    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @GetMapping("/")
    public ResponseEntity<List<InvoiceDto>> getInvoices() {
        List<InvoiceDto> invoiceDtos = invoiceService.getInvoices();
        return ResponseEntity.status(HttpStatus.OK).body(invoiceDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceDto> getInvoice(@PathVariable Long id) {
        InvoiceDto invoiceDto = invoiceService.getInvoice(id);
        return ResponseEntity.status(HttpStatus.OK).body(invoiceDto);
    }

    @PostMapping("/")
    public ResponseEntity<Map<String, String>> addInvoice(@RequestBody InvoiceDto invoiceDto) {
        invoiceService.addInvoice(invoiceDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Invoice created"));
    }

}
