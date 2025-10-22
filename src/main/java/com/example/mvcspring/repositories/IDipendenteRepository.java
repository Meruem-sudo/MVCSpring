package com.example.mvcspring.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mvcspring.entities.Dipendente;



public interface IDipendenteRepository extends JpaRepository<Dipendente, Long>{

	
	Dipendente findByCf(String cf);

	List<Dipendente> findByStipendioGreaterThanEqual(Double stipendio);
	
	
}
