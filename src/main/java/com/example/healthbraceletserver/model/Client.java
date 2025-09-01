package com.example.healthbraceletserver.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * Client class, represents the user of the application.
 */
@Entity
@Table
@Builder
public class Client  {
    @SequenceGenerator(
            name = "user_sequence",
            sequenceName = "user_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "user_sequence"
    )
    @Id
    private int id;

    @Setter
    @Getter
    private String username;
    @Getter
    @Setter
    private String password;

    @OneToOne(mappedBy="client",cascade= CascadeType.ALL)
    private Patient patient;


    public int getId() {
        return id;
    }

    public void setId(int idE) {
        this.id = id;
    }

    public Client(int id, String username, String password,Patient patient){
        this.id = id;
        this.username = username;
        this.password = password;
        this.patient = patient;
    }

    public Client(String username, String password, Patient patient) {
        this.username = username;
        this.password = password;
        this.patient = patient;
    }

    public Client() {

    }
}
