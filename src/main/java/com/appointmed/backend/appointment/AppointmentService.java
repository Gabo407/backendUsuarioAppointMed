package com.appointmed.backend.appointment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Appointment saveAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointmentsByUsuario(String correo) {
        return appointmentRepository.findByPacienteCorreo(correo);
    }

    @Transactional
    public void deleteAppointmentsByUsuario(String correo) {
        appointmentRepository.deleteByPacienteCorreo(correo);
    }
}
