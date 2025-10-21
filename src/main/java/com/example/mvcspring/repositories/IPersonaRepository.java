package com.example.mvcspring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.mvcspring.entities.Persona;


public interface IPersonaRepository extends JpaRepository<Persona, Integer>{


    Persona findByCf(String cf);


}
