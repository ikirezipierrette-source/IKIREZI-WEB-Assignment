package kigali.clinic.rw.service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import kigali.clinic.rw.domain.Doctor;
import kigali.clinic.rw.domain.Office;
import kigali.clinic.rw.domain.Specialization;
import kigali.clinic.rw.domain.repository.DoctorRepository;
import kigali.clinic.rw.domain.repository.OfficeRepository;
import kigali.clinic.rw.domain.repository.SpecializationRepository;
@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final SpecializationRepository specializationRepository;
    private final OfficeRepository officeRepository;
    public DoctorService(DoctorRepository doctorRepository,
                         SpecializationRepository specializationRepository,
                         OfficeRepository officeRepository) {
        this.doctorRepository = doctorRepository;
        this.specializationRepository = specializationRepository;
        this.officeRepository = officeRepository;
    }
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
    public Optional<Doctor> getDoctorById(UUID id) {
        return doctorRepository.findById(id);
    }
    public void deleteDoctor(UUID id) {
        doctorRepository.deleteById(id);
    }
    public List<Doctor> findBySpecialization(String name) {
        return doctorRepository.findBySpecializationNameIgnoreCase(name);
    }
    public List<Doctor> findDoctorsWithoutOffice() {
        return doctorRepository.findDoctorsWithoutOffice();
    }
    @Transactional
    public String addSpecialization(UUID doctorId, UUID specializationId) {
        Optional<Doctor> doctorOpt = doctorRepository.findById(doctorId);
        if (doctorOpt.isEmpty()) {
            return "The doctor with that id does not exist";
        }
        Optional<Specialization> specOpt = specializationRepository.findById(specializationId);
        if (specOpt.isEmpty()) {
            return "That specialization does not exist";
        }
        Doctor doctor = doctorOpt.get();
        Specialization specialization = specOpt.get();
        if (doctor.getSpecializations().contains(specialization)) {
            return "The doctor already has that specialization";
        }
        doctor.getSpecializations().add(specialization);
        doctorRepository.save(doctor);
        return "Specialization added to the doctor";
    }
    @Transactional
    public String removeSpecialization(UUID doctorId, UUID specializationId) {
        Optional<Doctor> doctorOpt = doctorRepository.findById(doctorId);
        if (doctorOpt.isEmpty()) {
            return "The doctor with that id does not exist";
        }
        Optional<Specialization> specOpt = specializationRepository.findById(specializationId);
        if (specOpt.isEmpty()) {
            return "That specialization does not exist";
        }
        Doctor doctor = doctorOpt.get();
        Specialization specialization = specOpt.get();
        if (!doctor.getSpecializations().contains(specialization)) {
            return "The doctor does not have that specialization";
        }
        doctor.getSpecializations().remove(specialization);
        doctorRepository.save(doctor);
        return "Specialization removed from the doctor";
    }
    @Transactional
    public String changeOffice(UUID doctorId, int officeNumber) {
        Optional<Doctor> doctorOpt = doctorRepository.findById(doctorId);
        if (doctorOpt.isEmpty()) {
            return "The doctor with that id does not exist";
        }
        Optional<Office> officeOpt = officeRepository.findByOfficeNumber(officeNumber);
        if (officeOpt.isEmpty()) {
            return "The office with that office number does not exist";
        }
        Office newOffice = officeOpt.get();
        if (newOffice.getDoctor() != null && !newOffice.getDoctor().getId().equals(doctorId)) {
            return "That office is taken by other doctor";
        }
        Doctor doctor = doctorOpt.get();
        if (doctor.getOffice() != null) {
            Office oldOffice = doctor.getOffice();
            oldOffice.setDoctor(null);
            officeRepository.save(oldOffice);
        }
        newOffice.setDoctor(doctor);
        officeRepository.save(newOffice);
        return "Office changed successfully";
    }
    public List<Doctor> searchByName(String name) {
        return doctorRepository.searchByName(name);
    }
    public List<Object[]> getWorkload(LocalDate start, LocalDate end) {
        return doctorRepository.findWorkload(start, end);
    }
}
