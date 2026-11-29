package kigali.clinic.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import kigali.clinic.rw.domain.Office;
import kigali.clinic.rw.domain.repository.OfficeRepository;

@Service
public class OfficeService {

    private final OfficeRepository officeRepository;

    public OfficeService(OfficeRepository officeRepository) {
        this.officeRepository = officeRepository;
    }

    public Office saveOffice(Office office) {
        return officeRepository.save(office);
    }

    public List<Office> getAllOffices() {
        return officeRepository.findAll();
    }

    public Optional<Office> getOfficeById(UUID id) {
        return officeRepository.findById(id);
    }

    public void deleteOffice(UUID id) {
        officeRepository.deleteById(id);
    }

    @Transactional
    public void deleteOfficeByNumber(int officeNumber) {
        Optional<Office> targetOffice = officeRepository.findByOfficeNumber(officeNumber);
        
        if (targetOffice.isPresent()) {
            Office foundOffice = targetOffice.get();
            
            if (foundOffice.getDoctor() != null) {
                foundOffice.getDoctor().setOffice(null);
                foundOffice.setDoctor(null);
                officeRepository.save(foundOffice); 
            }
            
            officeRepository.deleteById(foundOffice.getId());
        }
    }

    public Object getBusiestOffice() {
        return officeRepository.findBusiestOffice();
    }

    public List<Office> findFreeOffices() {
        return officeRepository.findFreeOffices();
    }

    public List<Office> searchOffices(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return officeRepository.findAll();
        }
        
        int searchId = 0;
        try {
            searchId = Integer.parseInt(keyword);
        } catch (NumberFormatException ex) { }

        return officeRepository.findByNameContainingIgnoreCaseOrOfficeNumber(keyword, searchId);
    }
}
