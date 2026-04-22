package org.example.session13_b5.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "prescription_details")
@Data
public class PrescriptionDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int quantity;
    @ManyToOne
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;
}
