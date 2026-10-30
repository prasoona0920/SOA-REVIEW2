package com.medicare.doctorservice.controller;
import com.medicare.doctorservice.model.Doctor;
import com.medicare.doctorservice.repo.DoctorRepository;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/doctors")
public class DoctorController {
 private final DoctorRepository repo;
 public DoctorController(DoctorRepository repo){this.repo=repo;}
 @GetMapping public List<Doctor> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Doctor> one(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PostMapping public ResponseEntity<Doctor> create(@RequestBody Doctor doctor){return ResponseEntity.ok(repo.save(doctor));}
 @PutMapping("/{id}") public ResponseEntity<Doctor> update(@PathVariable Long id,@RequestBody Doctor d){return repo.findById(id).map(old->{old.setName(d.getName());old.setSpecialization(d.getSpecialization());old.setFacility(d.getFacility());old.setAvailableFrom(d.getAvailableFrom());old.setAvailableTo(d.getAvailableTo());return ResponseEntity.ok(repo.save(old));}).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
