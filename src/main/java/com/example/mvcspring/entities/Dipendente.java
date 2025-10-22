package com.example.mvcspring.entities;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name="dipendenti")
public class Dipendente extends Persona {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="stipendio",nullable = false)
    private double stipendio;

    @Column(name = "data_di_assunzione",nullable = false)
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataDiAssunzione;

    @Enumerated(EnumType.STRING)
    @Column(name ="ruolo",nullable = false)
    private Ruolo tipoRuolo;

}
