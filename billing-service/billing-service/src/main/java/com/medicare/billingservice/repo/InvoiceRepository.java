package com.medicare.billingservice.repo;
import com.medicare.billingservice.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
public interface InvoiceRepository extends JpaRepository<Invoice,Long> {}
