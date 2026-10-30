package com.medicare.billingservice.controller;

import com.medicare.billingservice.model.Invoice;
import com.medicare.billingservice.repo.InvoiceRepository;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

    private final InvoiceRepository repo;

    @Value("${medicare.internal.service-token}")
    private String serviceToken;

    public BillingController(InvoiceRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Invoice> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Invoice> one(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/invoices")
    public ResponseEntity<?> create(
            @RequestBody Invoice invoice,
            @RequestHeader(value = "X-Service-Token", required = false)
            String token) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        boolean isAdmin = authentication != null
                && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        boolean isAppointmentService =
                serviceToken.equals(token);

        if (!isAdmin && !isAppointmentService) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Not authorized to create invoice");
        }

        invoice.setStatus("UNPAID");

        return ResponseEntity.ok(repo.save(invoice));
    }

    @PatchMapping("/{id}/pay")
    public ResponseEntity<?> pay(@PathVariable Long id) {
        return repo.findById(id)
                .map(i -> {
                    i.setStatus("PAID");
                    return ResponseEntity.ok(repo.save(i));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}