package com.airtribe.LibraryManagementSystem.service;

import com.airtribe.LibraryManagementSystem.entity.Patron;
import com.airtribe.LibraryManagementSystem.repository.PatronRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatronService {
    @Autowired
    private PatronRepository patronRepository;
    public List<Patron> findAll() {
        return patronRepository.findAll();
    }
    public Patron addPatron(Patron patron) {
        return patronRepository.save(patron);
    }
    public Patron updatePatronByPhone(String phone, Patron updatedPatron) {
        Patron existingPatron = patronRepository.findByPhone(phone);

        if (existingPatron == null) {
            throw new RuntimeException("Patron with phone " + phone + " not found");
        }

        // Update fields (except phone, since it's the unique identifier)
        existingPatron.setName(updatedPatron.getName());
        existingPatron.setEmail(updatedPatron.getEmail());

        return patronRepository.save(existingPatron);
    }

}
