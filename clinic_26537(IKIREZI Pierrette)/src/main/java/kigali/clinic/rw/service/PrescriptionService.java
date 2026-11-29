package kigali.clinic.rw.service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import kigali.clinic.rw.domain.Appointment;
import kigali.clinic.rw.domain.AppointmentStatus;
import kigali.clinic.rw.domain.Prescription;
import kigali.clinic.rw.domain.repository.AppointmentRepository;
import kigali.clinic.rw.domain.repository.PrescriptionRepository;
@Service
public class PrescriptionService {
    private final PrescriptionRepository prescriptionRepository;
    private final AppointmentRepository appointmentRepository;
    public PrescriptionService(PrescriptionRepository prescriptionRepository,
                               AppointmentRepository appointmentRepository) {
        this.prescriptionRepository = prescriptionRepository;
        this.appointmentRepository = appointmentRepository;
    }
    public String savePrescription(Prescription prescription, UUID appointmentId) {
        Optional<Appointment> opt = appointmentRepository.findById(appointmentId);
        if (opt.isEmpty()) {
            return "The appointment with that id does not exist";
        }
        Appointment appointment = opt.get();
        if (appointment.getStatus() != AppointmentStatus.COMPLETED) {
            return "Prescriptions are only for COMPLETED appointments";
        }
        prescription.setIssuedDate(LocalDate.now());
        prescription.setAppointment(appointment);
        prescriptionRepository.save(prescription);
        return "Prescription saved successfully";
    }
    public Object getByAppointment(UUID appointmentId) {
        if (!appointmentRepository.existsById(appointmentId)) {
            return "The appointment with that id does not exist";
        }
        return prescriptionRepository.findByAppointmentId(appointmentId);
    }
    public List<Prescription> getByPatient(String ssNumber) {
        return prescriptionRepository.findByPatientSsNumber(ssNumber);
    }
    public String updatePrescription(UUID id, Prescription body) {
        Optional<Prescription> opt = prescriptionRepository.findById(id);
        if (opt.isEmpty()) {
            return "The prescription with that id does not exist";
        }
        Prescription existing = opt.get();
        existing.setMedicineName(body.getMedicineName());
        existing.setDosage(body.getDosage());
        existing.setDurationDays(body.getDurationDays());
        prescriptionRepository.save(existing);
        return "Prescription updated successfully";
    }
    public String deletePrescription(UUID id) {
        if (!prescriptionRepository.existsById(id)) {
            return "The prescription with that id does not exist";
        }
        prescriptionRepository.deleteById(id);
        return "Prescription deleted successfully";
    }
    public List<Object[]> getTopMedicines() {
        return prescriptionRepository.findTopMedicines();
    }
}
