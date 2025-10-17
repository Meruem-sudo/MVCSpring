package com.example.mvcspring.entities;


import jakarta.persistence.*;

@Entity
@Table (name="persone")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

}
