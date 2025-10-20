package com.example.mvcspring.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.mvcspring.entities.Persona;
import com.example.mvcspring.repositories.IPersonaRepository;

@Service
public class PersonaService {

    private final IPersonaRepository personaRepo;

    public PersonaService(IPersonaRepository personaRepo)
    {

        this.personaRepo=personaRepo;
    }




    public Persona inserisciPersona(Persona p)
    {

        return personaRepo.save(p);


    }


    public List<Persona> selectAll()
    {
        return personaRepo.findAll();

    }

    public Persona selectById(Integer id)
    {

        Persona p;
        try {
            p=personaRepo.findById(id)
                    .orElseThrow(()-> new IllegalArgumentException("Persona non trovata") );
        } catch (Exception e) {
            p=null;
        }

        return p;


    }





}
