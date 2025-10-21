package com.example.mvcspring.services;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.example.mvcspring.entities.Persona;
import com.example.mvcspring.repositories.IPersonaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PersonaService {

    private final IPersonaRepository personaRepo;

    public PersonaService(IPersonaRepository personaRepo)
    {

        this.personaRepo=personaRepo;
    }




    public Persona inserisciPersona(Persona p)
    {
        Persona p2;
        try{
            p2 = personaRepo.save(p);
        }catch (DataIntegrityViolationException e)
        {
            throw new IllegalArgumentException("Codice fiscale già presente");
        }

        return p2;



    }


    public List<Persona> selectAll()
    {
        return personaRepo.findAll();

    }

    public Persona selectById(Integer id)
    {

        Persona p = personaRepo.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Persona non trovata") );

        return p;


    }


    public void deleteById(Integer id)
    {
        if(!personaRepo.existsById(id)){

            throw new EntityNotFoundException("Persona con il seguente id "+id+" non trovata");
        }

        personaRepo.deleteById(id);

    }


    public Persona selectByCf(String cf)
    {

        Persona p;
        p=personaRepo.findByCf(cf);
        if(p!=null)
            return p;
        else
            throw new EntityNotFoundException("Persona con il seguente cf "+cf+" non trovata");

    }


}
