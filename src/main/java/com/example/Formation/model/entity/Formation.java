package com.example.Formation.model.entity;

import com.example.Formation.model.enums.FormationCategory;
import com.example.Formation.model.enums.FormationType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;
import java.awt.*;
import java.time.LocalDateTime;

@Entity
@Table(name="formations")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Formation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private FormationCategory category;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private FormationType type;
    @Column(nullable = false)
    private double price = 0.0;
    @Column(name = "image", columnDefinition="BYTEA", nullable = true)
    private byte[] image;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="prof_id", nullable = false)
    @JsonManagedReference
    private Prof prof;

    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EtudiantLike> likes;

    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<EtudiantComment> comments;

    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EtudiantVue> vues;

    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EtudiantPaid> paids;
}
