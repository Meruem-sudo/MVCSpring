package com.example.mvcspring.utility;

import com.example.mvcspring.dto.RequestDipendenteDto;
import com.example.mvcspring.entities.Dipendente;
import com.example.mvcspring.entities.Permission;
import com.example.mvcspring.entities.User;



public class Utility {

	
	
	public static RequestDipendenteDto parseDto(Dipendente d)
	{

		User u=d.getUser();
        Permission p = u.getPermission();
        RequestDipendenteDto dto=new RequestDipendenteDto();
		dto.setId(d.getId());
		dto.setCf(d.getCf());
		dto.setNome(d.getNome());
		dto.setCognome(d.getCognome());
		dto.setDataDiNascita(d.getDataDiNascita());
		dto.setStipendio(d.getStipendio());
		dto.setDataDiAssunzione(d.getDataDiAssunzione());
		dto.setTipoRuolo(d.getTipoRuolo());


		dto.setIdUser(u.getId());
		dto.setEmail(u.getEmail());
		dto.setUsername(u.getUsername());
		dto.setPassword(u.getPassword());

        dto.setIdPermission(p.getId());
        dto.setTipoPermesso(p.getTipo());
		
		//System.out.println("Dip recuperato"+d);
		//System.out.println("User recuperato"+u);
		
		return dto;
		
	}
	
	
	public static Dipendente parseReverceDto(RequestDipendenteDto dto,Permission p)
	{
		Dipendente d=new Dipendente();
		User u=new User();
		d.setId(dto.getId());
		d.setCf(dto.getCf());
		d.setNome(dto.getNome());
		d.setCognome(dto.getCognome());
		d.setDataDiNascita(dto.getDataDiNascita());
		d.setStipendio(dto.getStipendio());
		d.setDataDiAssunzione(dto.getDataDiAssunzione());
		d.setTipoRuolo(dto.getTipoRuolo());


		u.setId(dto.getIdUser());
		u.setEmail(dto.getEmail());
		u.setUsername(dto.getUsername());
		u.setPassword(dto.getPassword());
        u.setPermission(p);

		d.setUser(u);



		return d;
	}
	
	
	
}
