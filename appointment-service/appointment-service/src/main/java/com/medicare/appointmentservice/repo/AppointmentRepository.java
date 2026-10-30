package com.medicare.appointmentservice.repo;
import com.medicare.appointmentservice.model.Appointment;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
 boolean existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(Long doctorId,LocalDate date,LocalTime time,String status);
}
