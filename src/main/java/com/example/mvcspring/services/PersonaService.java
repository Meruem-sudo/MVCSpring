package com.example.mvcspring.services;

import java.net.BindException;
import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;

import com.example.mvcspring.entities.Dipendente;
import com.example.mvcspring.entities.Persona;
import com.example.mvcspring.repositories.IDipendenteRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PersonaService {
	
	private final IDipendenteRepository personaRepo;
	
	
	public PersonaService(IDipendenteRepository personaRepo)
	{
		
		this.personaRepo=personaRepo;
	}
	
	
	
	
	public Dipendente inserisciDipendente(Dipendente d) throws BindException
	{
				
		Dipendente dip;
		
		try {
			dip=personaRepo.save(d);
		}catch(Exception e)
		{
			throw new BindException("Inserimento non riuscito!");
			
		}
		
		return dip;
	
			
		
	}	
	
	
	public List<Dipendente> selectAll()
	{
		return personaRepo.findAll();
		
	}
	
	public Dipendente selectById(Long id)
	{

        return personaRepo.findById(id)
                    .orElseThrow(()-> new IllegalArgumentException("Dipendente non trovato") );
		
		
	}
		
	
	public void deleteById(Long id)
	{
	    if(!personaRepo.existsById(id)){
	    	
	    	throw new EntityNotFoundException("Dipendente con il seguente id "+id+" non trovato");
	    }
		
		personaRepo.deleteById(id);
		
	}
	
	
	public Dipendente selectByCf(String cf)
	{
		
		Dipendente p;
		p=personaRepo.findByCf(cf);
		if(p!=null)		
			return p;	
		else
			throw new EntityNotFoundException("Dipendente con il seguente cf "+cf+" non trovata");
    
	}

	
	public Dipendente editPersona(Dipendente p)
	{
		Dipendente pers;
		
		try {
			pers=personaRepo.save(p);
		} catch (DataIntegrityViolationException e) {
			throw new IllegalArgumentException("Il CF già è presente!");
		}
		
		return pers;
	}

    public List<Dipendente> findByStipendio(Double stipendio)
    {
        return personaRepo.findByStipendioGreaterThanEqual(stipendio);
    }
	
	

}
