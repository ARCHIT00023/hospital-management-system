package com.example.hospital_management_system.controller;
import com.example.hospital_management_system.service.PatientService; 
import java.util.List ;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service = new PatientService();

    @PostMapping
    public Patient add(@RequestBody Patient p) {
        return service.create(p);
    }

    @GetMapping
    public List<Patient> getAll() {
        return (List<Patient>) service.getAll();
    }

    @GetMapping("/{id}")
    public Patient get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Patient update(@PathVariable Long id, @RequestBody Patient p) {
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}