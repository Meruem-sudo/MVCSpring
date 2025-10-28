package com.example.mvcspring.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.mvcspring.entities.*;
import com.example.mvcspring.repositories.IPermissionRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.example.mvcspring.dto.RequestDipendenteDto;
import com.example.mvcspring.repositories.IDipendenteRepository;
import com.example.mvcspring.repositories.IUserRepository;
import com.example.mvcspring.utility.Utility;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DipendenteService {

	private final IDipendenteRepository personaRepo;
	private final IUserRepository userRepo;
    private final IPermissionRepository permissionRepo;

	public DipendenteService(IDipendenteRepository personaRepo,IUserRepository userRepo,IPermissionRepository permissionRepo)
	{

		this.personaRepo=personaRepo;
		this.userRepo=userRepo;
        this.permissionRepo=permissionRepo;
	}




	public Dipendente inserisciDto(RequestDipendenteDto dto) 
	{
        Permission p = findPermesso(dto.getTipoPermesso());
		User u=new User(dto.getEmail(), dto.getUsername(), dto.getPassword(),p);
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


	public List<RequestDipendenteDto> selectAll()
	{

        List<RequestDipendenteDto> dto = new ArrayList<>();
		List<Dipendente> list = personaRepo.findAll();
        for (Dipendente d : list )
        {
            dto.add(Utility.parseDto(d));
        }
        return dto;

	}

    public Page<Dipendente> findAll(int page, int size)
    {

        Pageable firstPageWithTwoElements = PageRequest.of(page,size);

        return personaRepo.findAll(firstPageWithTwoElements);


    }

	public Dipendente selectById(Long id)
	{

		Dipendente p=personaRepo.findById(id)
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


	public Dipendente selectByCf(String cf)
	{

		Dipendente d;
		d=personaRepo.findByCf(cf);
		if(d!=null)		
			return d;	
		else
			throw new EntityNotFoundException("Persona con il seguente cf "+cf+" non trovata");

	}


	public Dipendente editPersona(RequestDipendenteDto dto)
	{
		Permission p = findPermesso(dto.getTipoPermesso());
        dto.setIdPermission(p.getId());
		Dipendente dip=Utility.parseReverceDto(dto,p);
		
		
		

		try {
			dip=personaRepo.save(dip);
		} catch (DataIntegrityViolationException e) {
			throw new IllegalArgumentException("Il CF già è presente!");
		}

		return dip;
	}

	public List<Dipendente> selectByStipendio(Double stipendio)
	{

		List<Dipendente> list;
		list=personaRepo.findByStipendio(stipendio);
		if(!list.isEmpty())		
			return list;	
		else
			throw new EntityNotFoundException("Nessun dipendente trovato con questo stipendio"+stipendio);

	}




	public Dipendente selectByEmail(String email) 
	{
		Dipendente d;
		User u=userRepo.findByEmail(email);
        if(u!=null) {
            d = u.getDipendente();
            return d;
        }
		else
			throw new EntityNotFoundException("Dipendente con la seguente email "+email+" non trovato");

		
	}

    public List<Dipendente> findByPermission(PermissionType permesso)
    {
        List<Dipendente> list;
        list = personaRepo.findByUser_Permission_Tipo(permesso);
        if(!list.isEmpty()) {
            return list;
        }
        else
            throw new EntityNotFoundException("Dipendente con il seguente permesso "+permesso+" non trovato");


    }



    public Permission findPermesso(PermissionType permesso)
    {

        Permission p = permissionRepo.findByTipo(permesso);
        return p;
    }
    public List<Permission> findAllPerm()
    {
        return permissionRepo.findAll();
    }

    public List<Dipendente> findByDataDiNascitaBefore(LocalDate età)
    {

        return personaRepo.findByDataDiNascitaLessThanEqual(età);

    }
}
