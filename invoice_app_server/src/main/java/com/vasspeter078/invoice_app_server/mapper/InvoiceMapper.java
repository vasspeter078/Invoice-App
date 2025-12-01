package com.vasspeter078.invoice_app_server.mapper;

import com.vasspeter078.invoice_app_server.dto.InvoiceDto;
import com.vasspeter078.invoice_app_server.model.Invoice;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class InvoiceMapper {

    public InvoiceDto invoiceToInvoiceDto(Invoice invoice) {
        if (invoice == null) {
            return null;
        }
        InvoiceDto dto = new InvoiceDto();
        dto.setId(invoice.getId());
        dto.setCustomerName(invoice.getCustomerName());
        dto.setIssueDate(invoice.getIssueDate());
        dto.setDueDate(invoice.getDueDate());
        dto.setItemName(invoice.getItemName());
        dto.setComment(invoice.getComment());
        dto.setPrice(invoice.getPrice());
        return dto;
    }

    public List<InvoiceDto> invoiceListToInvoiceDtoList(List<Invoice> invoices) {
        if (invoices == null) {
            return Collections.emptyList();
        }
        return invoices
                .stream()
                .map(invoice -> invoiceToInvoiceDto(invoice))
                .collect(Collectors.toList());
    }

    public Invoice invoiceDtoToInvoice(InvoiceDto invoiceDto) {
        if (invoiceDto == null) {
            return null;
        }
        Invoice invoice = new Invoice();
        invoice.setCustomerName(invoiceDto.getCustomerName());
        invoice.setIssueDate(invoiceDto.getIssueDate());
        invoice.setDueDate(invoiceDto.getDueDate());
        invoice.setItemName(invoiceDto.getItemName());
        invoice.setComment(invoiceDto.getComment());
        invoice.setPrice(invoiceDto.getPrice());
        return invoice;
    }

}
