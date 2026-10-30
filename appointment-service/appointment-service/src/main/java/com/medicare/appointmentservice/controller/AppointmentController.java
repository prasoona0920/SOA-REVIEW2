package com.medicare.appointmentservice.controller;
import com.medicare.appointmentservice.client.BillingClient;
import com.medicare.appointmentservice.client.DoctorClient;
import com.medicare.appointmentservice.model.Appointment;
import com.medicare.appointmentservice.repo.AppointmentRepository;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/appointments")
public class AppointmentController {
 private final AppointmentRepository repo; private final DoctorClient doctorClient; private final BillingClient billingClient;
 public AppointmentController(AppointmentRepository repo,DoctorClient doctorClient,BillingClient billingClient){this.repo=repo;this.doctorClient=doctorClient;this.billingClient=billingClient;}
 @GetMapping public List<Appointment> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Appointment> one(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PostMapping public ResponseEntity<?> book(@RequestBody Appointment a){
  if(a.getPatientId()==null||a.getDoctorId()==null||a.getAppointmentDate()==null||a.getAppointmentTime()==null)
   return ResponseEntity.badRequest().body(Map.of("error","patientId, doctorId, appointmentDate and appointmentTime are required"));
  try { doctorClient.getDoctor(a.getDoctorId()); }
  catch(Exception e){return ResponseEntity.badRequest().body(Map.of("error","Doctor not found or doctor-service unavailable"));}
  if(repo.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(a.getDoctorId(),a.getAppointmentDate(),a.getAppointmentTime(),"CANCELLED"))
   return ResponseEntity.status(409).body(Map.of("error","This doctor time slot is already booked"));
  a.setStatus("BOOKED"); Appointment saved=repo.save(a);
  try {
   Map<String,Object> request=Map.of("appointmentId",saved.getId(),"patientId",saved.getPatientId(),"doctorId",saved.getDoctorId(),"amount",500.0);
   Map<String,Object> invoice=billingClient.createInvoice(request);
   Object invoiceId=invoice.get("id"); if(invoiceId instanceof Number){saved.setInvoiceId(((Number)invoiceId).longValue());saved=repo.save(saved);}
  } catch(Exception ex) { /* Appointment remains booked; report is retrievable and invoice can be created separately. */ }
  return ResponseEntity.ok(saved);
 }
 @PatchMapping("/{id}/cancel") public ResponseEntity<?> cancel(@PathVariable Long id){return repo.findById(id).map(a->{a.setStatus("CANCELLED");return ResponseEntity.ok(repo.save(a));}).orElse(ResponseEntity.notFound().build());}
}
