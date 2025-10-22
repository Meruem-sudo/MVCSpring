package com.example.mvcspring.services;

import java.net.BindException;
import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;

import com.example.mvcspring.dto.RequestDipendenteDto;
import com.example.mvcspring.entities.Dipendente;
import com.example.mvcspring.entities.Persona;
import com.example.mvcspring.entities.User;
import com.example.mvcspring.repositories.IDipendenteRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DipendenteService {

	private final IDipendenteRepository personaRepo;


	public DipendenteService(IDipendenteRepository personaRepo)
	{

		this.personaRepo=personaRepo;
	}




	public Dipendente inserisciDto(RequestDipendenteDto dto) 
	{

		User u=new User(dto.getEmail(), dto.getUsername(), dto.getPassword());
		Dipendente d=new Dipendente(dto.getNome(), dto.getCognome(), dto.getCf(), dto.getDataDiNascita(), dto.getStipendio(), dto.getDataDiAssunzione(), dto.getTipoRuolo(),u);

		
		Dipendente dip;

		try {
			dip=personaRepo.save(d);
			System.out.println("Dipendente inserito"+dip);
		} catch (DataIntegrityViolationException e) {
			throw new IllegalArgumentException("Il CF già è presente!");
		}

		return dip;
	}	


	public List<Dipendente> selectAll()
	{
		return personaRepo.findAll();

	}

	public Persona selectById(Long id)
	{

		Persona p=personaRepo.findById(id)
				.orElseThrow(()-> new IllegalArgumentException("Persona non trovata") );

		return p;


	}


	public void deleteById(Long id)
	{
		if(!personaRepo.existsById(id)){

			throw new EntityNotFoundException("Persona con il seguente id "+id+" non trovata");
		}

		personaRepo.deleteById(id);

	}


	public Persona selectByCf(String cf)
	{

		Dipendente p;
		p=personaRepo.findByCf(cf);
		if(p!=null)		
			return p;	
		else
			throw new EntityNotFoundException("Persona con il seguente cf "+cf+" non trovata");

	}


	public Persona editPersona(Dipendente p)
	{
		Persona pers;

		try {
			pers=personaRepo.save(p);
		} catch (DataIntegrityViolationException e) {
			throw new IllegalArgumentException("Il CF già è presente!");
		}

		return pers;
	}

	public List<Dipendente> selectByStipendio(Double stipendio)
	{

		List<Dipendente> list;
		list=personaRepo.findByStipendioGreaterThanEqual(stipendio);
		if(!list.isEmpty())		
			return list;	
		else
			throw new EntityNotFoundException("Nessun dipendente trovato con questo stipendio"+stipendio);

	}


}
