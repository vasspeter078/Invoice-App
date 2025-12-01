package com.vasspeter078.invoice_app_server.repository;

import com.vasspeter078.invoice_app_server.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}
