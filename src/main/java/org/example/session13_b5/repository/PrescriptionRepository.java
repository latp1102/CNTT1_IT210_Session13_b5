package org.example.session13_b5.repository;

import jakarta.transaction.Transactional;
import org.example.session13_b5.model.Prescription;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class PrescriptionRepository {
    @Autowired
    private SessionFactory sessionFactory;
    public List<Prescription> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("SELECT DISTINCT p FROM Prescription p LEFT JOIN FETCH p.details", Prescription.class
        ).getResultList();
    }

    public void save(Prescription prescription) {
        sessionFactory.getCurrentSession().saveOrUpdate(prescription);
    }

    public List<Prescription> searchByPatient(String code) {
        return sessionFactory.getCurrentSession().createQuery(
                "FROM Prescription p WHERE p.patientCode LIKE :code", Prescription.class).setParameter("code", "%" + code + "%").getResultList();
    }
}
