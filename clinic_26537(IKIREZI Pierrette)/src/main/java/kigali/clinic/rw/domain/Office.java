package kigali.clinic.rw.domain;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
@Entity
@Table(name = "office")
@JsonIgnoreProperties({"doctor"})
public class Office {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "office_number", unique = true, nullable = false)
    private int officeNumber;
    @Column(name = "name", nullable = false)
    private String name;
    @OneToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;
    public Office() {
    }
    public UUID getId() { 
        return id; 
    }
    public void setId(UUID id) { 
        this.id = id; 
    }
    public int getOfficeNumber() { 
        return officeNumber; 
    }
    public void setOfficeNumber(int officeNumber) { 
        this.officeNumber = officeNumber; 
    }
    public String getName() { 
        return name; 
    }
    public void setName(String name) { 
        this.name = name; 
    }
    public Doctor getDoctor() { 
        return doctor; 
    }
    public void setDoctor(Doctor doctor) { 
        this.doctor = doctor; 
    }
}
