package com.medicare.appointmentservice.client;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.medicare.appointmentservice.config.FeignClientConfig;

@FeignClient(
    name = "doctor-service",
    configuration = FeignClientConfig.class
)
public interface DoctorClient {

    @GetMapping("/api/doctors/{id}")
    Map<String, Object> getDoctor(@PathVariable("id") Long id);
}