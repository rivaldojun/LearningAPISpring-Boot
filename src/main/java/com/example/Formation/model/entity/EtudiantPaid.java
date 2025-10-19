package com.example.Formation.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="etudiant_paid")
@Getter
@Setter
public class EtudiantPaid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;


    @ManyToOne
    @JoinColumn(name = "formation_id", nullable = false)
    private Formation formation;
}
