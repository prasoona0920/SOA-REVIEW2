
package com.medicare.appointment;

import com.medicare.appointmentservice.controller.AppointmentController;
import com.medicare.appointmentservice.client.BillingClient;
import com.medicare.appointmentservice.client.DoctorClient;
import com.medicare.appointmentservice.model.Appointment;
import com.medicare.appointmentservice.repo.AppointmentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AppointmentControllerTest {

    private AppointmentRepository repo;
    private DoctorClient doctorClient;
    private BillingClient billingClient;
    private AppointmentController controller;

    @BeforeEach
    void setUp() {
        repo = mock(AppointmentRepository.class);
        doctorClient = mock(DoctorClient.class);
        billingClient = mock(BillingClient.class);

        controller = new AppointmentController(
            repo, doctorClient, billingClient
        );
    }

    @Test
    void testGetAllAppointments() {
        when(repo.findAll()).thenReturn(List.of());
        assertTrue(controller.all().isEmpty());
    }

    @Test
    void testAppointmentNotFound() {
        when(repo.findById(999L)).thenReturn(Optional.empty());

        ResponseEntity<Appointment> response = controller.one(999L);

        assertEquals(404, response.getStatusCode().value());
    }

    @Test
    void testMissingAppointmentFields() {
        Appointment a = new Appointment();

        ResponseEntity<?> response = controller.book(a);

        assertEquals(400, response.getStatusCode().value());
        verify(repo, never()).save(any(Appointment.class));
    }

    @Test
    void testDuplicateAppointment() {
        Appointment a = new Appointment();
        a.setPatientId(1L);
        a.setDoctorId(1L);
        a.setAppointmentDate(LocalDate.of(2026, 11, 5));
        a.setAppointmentTime(LocalTime.of(10, 30));

        when(repo.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
            1L, a.getAppointmentDate(),
            a.getAppointmentTime(), "CANCELLED"
        )).thenReturn(true);

        ResponseEntity<?> response = controller.book(a);

        assertEquals(409, response.getStatusCode().value());
        verify(repo, never()).save(any(Appointment.class));
    }

    @Test
    void testSuccessfulAppointmentBooking() {
        Appointment a = new Appointment();
        a.setPatientId(1L);
        a.setDoctorId(1L);
        a.setAppointmentDate(LocalDate.of(2026, 11, 5));
        a.setAppointmentTime(LocalTime.of(10, 30));

        ReflectionTestUtils.setField(a, "id", 1L);

        when(repo.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
            1L, a.getAppointmentDate(),
            a.getAppointmentTime(), "CANCELLED"
        )).thenReturn(false);

        when(repo.save(any(Appointment.class))).thenAnswer(invocation ->
            invocation.getArgument(0)
        );

        when(billingClient.createInvoice(anyMap()))
            .thenReturn(Map.of("id", 10));

        ResponseEntity<?> response = controller.book(a);

        assertEquals(200, response.getStatusCode().value());
        assertEquals("BOOKED", a.getStatus());
        assertEquals(10L, a.getInvoiceId());

        verify(billingClient).createInvoice(anyMap());
    }
}
