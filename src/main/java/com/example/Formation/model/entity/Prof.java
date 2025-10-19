package com.example.Formation.model.entity;

import com.example.Formation.model.enums.Nationality;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="profs")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Prof extends User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @OneToMany(mappedBy = "prof", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonBackReference
    private List<Formation> formations;


}
