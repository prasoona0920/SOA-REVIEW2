package com.medicare.appointmentservice.client;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.medicare.appointmentservice.config.FeignClientConfig;

@FeignClient(
    name = "billing-service",
    configuration = FeignClientConfig.class
)
public interface BillingClient {

    @PostMapping("/api/billing/invoices")
    Map<String, Object> createInvoice(@RequestBody Map<String, Object> invoice);
}