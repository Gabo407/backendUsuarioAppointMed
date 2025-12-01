package com.appointmed.backend.appointment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
        return ResponseEntity.ok(appointmentService.saveAppointment(appointment));
    }

    @GetMapping("/usuario/{correo}")
    public ResponseEntity<List<Appointment>> getAppointmentsByUsuario(@PathVariable String correo) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByUsuario(correo));
    }

    @DeleteMapping("/usuario/{correo}")
    public ResponseEntity<Void> deleteAppointmentsByUsuario(@PathVariable String correo) {
        appointmentService.deleteAppointmentsByUsuario(correo);
        return ResponseEntity.ok().build();
    }
}
