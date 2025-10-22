package com.example.mvcspring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mvcspring.entities.Dipendente;

import java.util.List;


public interface IDipendenteRepository extends JpaRepository<Dipendente, Long>{

	
	Dipendente findByCf(String cf);
    List<Dipendente> findByStipendioGreaterThanEqual(Double stipendio);
	
	
}
