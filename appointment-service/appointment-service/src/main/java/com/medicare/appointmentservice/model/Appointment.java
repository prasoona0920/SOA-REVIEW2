package com.medicare.appointmentservice.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Table(uniqueConstraints=@UniqueConstraint(columnNames={"doctorId","appointmentDate","appointmentTime"}))
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long patientId; private Long doctorId;
 private LocalDate appointmentDate; private LocalTime appointmentTime;
 private String status="BOOKED"; private Long invoiceId;
 public Appointment(){}
 public Long getId(){return id;} public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
 public Long getDoctorId(){return doctorId;} public void setDoctorId(Long v){doctorId=v;}
 public LocalDate getAppointmentDate(){return appointmentDate;} public void setAppointmentDate(LocalDate v){appointmentDate=v;}
 public LocalTime getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(LocalTime v){appointmentTime=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public Long getInvoiceId(){return invoiceId;} public void setInvoiceId(Long v){invoiceId=v;}
}
