package org.example.session13_b5.Service;

import jakarta.transaction.Transactional;
import org.example.session13_b5.model.Prescription;
import org.example.session13_b5.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PrescriptionService {
    @Autowired
    private PrescriptionRepository repository;
    public List<Prescription> getAll() {
        return repository.findAll();
    }
    public void save(Prescription p) {
        p.getDetails().forEach(d -> {
            if (d.getQuantity() < 0) {
                throw new RuntimeException("Số lượng ko âm");
            }
            d.setPrescription(p);
        });
        repository.save(p);
    }
    public List<Prescription> search(String code) {
        return repository.searchByPatient(code);
    }
}
