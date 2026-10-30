package com.medicare.billingservice.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Invoice {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long appointmentId;
 private Long patientId;
 private Long doctorId;
 private double amount;
 private String status="UNPAID";
 private LocalDateTime createdAt=LocalDateTime.now();
 public Invoice(){}
 public Long getId(){return id;} public Long getAppointmentId(){return appointmentId;} public void setAppointmentId(Long v){appointmentId=v;}
 public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
 public Long getDoctorId(){return doctorId;} public void setDoctorId(Long v){doctorId=v;}
 public double getAmount(){return amount;} public void setAmount(double v){amount=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
