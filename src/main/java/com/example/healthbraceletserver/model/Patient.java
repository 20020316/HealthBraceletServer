package com.example.healthbraceletserver.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Patient {

    @SequenceGenerator(
            name = "patient_sequence",
            sequenceName = "patient_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "patient_sequence"
    )

    @Id
    private int id;

    private String name;

    private String surname;

    private String birthdate;

    private String address;

    private int age;

    @OneToOne
    @JoinColumn(name="client_id",unique=true)
    private Client client;

}
