package com.vasspeter078.invoice_app_server.service;

import com.vasspeter078.invoice_app_server.dto.InvoiceDto;
import com.vasspeter078.invoice_app_server.exception.InvoiceNotFoundException;
import com.vasspeter078.invoice_app_server.mapper.InvoiceMapper;
import com.vasspeter078.invoice_app_server.model.Invoice;
import com.vasspeter078.invoice_app_server.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InvoiceService {

    private InvoiceRepository invoiceRepository;

    private InvoiceMapper invoiceMapper;

    @Autowired
    public InvoiceService(InvoiceRepository invoiceRepository, InvoiceMapper invoiceMapper) {
        this.invoiceRepository = invoiceRepository;
        this.invoiceMapper = invoiceMapper;
    }

    public List<InvoiceDto> getInvoices() {
        List<Invoice> invoices = invoiceRepository.findAll();
        return invoiceMapper.invoiceListToInvoiceDtoList(invoices);
    }

    public InvoiceDto getInvoice(Long id) {
        Optional<Invoice> invoiceOptional = invoiceRepository.findById(id);
        if (invoiceOptional.isEmpty()) {
            throw new InvoiceNotFoundException(id);
        }
        return invoiceMapper.invoiceToInvoiceDto(invoiceOptional.get());
    }

    public void addInvoice(InvoiceDto invoiceDto) {
        Invoice invoice = invoiceMapper.invoiceDtoToInvoice(invoiceDto);
        invoiceRepository.save(invoice);
    }

}
