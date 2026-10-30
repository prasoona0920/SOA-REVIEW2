package com.medicare.doctorservice.repo;
import com.medicare.doctorservice.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DoctorRepository extends JpaRepository<Doctor,Long> {}
