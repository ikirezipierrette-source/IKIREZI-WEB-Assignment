package kigali.clinic.rw.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import kigali.clinic.rw.domain.Office;
import kigali.clinic.rw.service.OfficeService;

@RestController
@RequestMapping("/api/offices")
@CrossOrigin(origins = "*")
public class OfficeController {

    private final OfficeService officeService;

    public OfficeController(OfficeService officeService) {
        this.officeService = officeService;
    }

    @PostMapping("/save")
    public ResponseEntity<Office> save(@RequestBody Office office) {
        return ResponseEntity.ok(officeService.saveOffice(office));
    }

    @GetMapping
    public List<Office> getAll(@RequestParam(required = false) String search) {
        if (search != null && !search.trim().isEmpty()) {
            return officeService.searchOffices(search);
        }
        return officeService.getAllOffices();
    }

    @DeleteMapping("/delete/number/{officeNumber}")
    public ResponseEntity<Void> deleteByNumber(@PathVariable int officeNumber) {
        officeService.deleteOfficeByNumber(officeNumber);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Office> getById(@PathVariable UUID id) {
        return officeService.getOfficeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/busiest")
    public ResponseEntity<Object> busiest() {
        return ResponseEntity.ok(officeService.getBusiestOffice());
    }

    @GetMapping("/free")
    public List<Office> free() {
        return officeService.findFreeOffices();
    }
}