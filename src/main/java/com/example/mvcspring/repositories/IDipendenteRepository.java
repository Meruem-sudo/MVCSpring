package com.example.mvcspring.repositories;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;

import com.example.mvcspring.entities.PermissionType;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mvcspring.entities.Dipendente;
import org.springframework.data.jpa.repository.Query;


public interface IDipendenteRepository extends JpaRepository<Dipendente, Long>{


	Dipendente findByCf(String cf);

    @Query("Select d from Dipendente d where d.stipendio >= ?1")
	List<Dipendente> findByStipendio(Double stipendio);
    List<Dipendente> findByDataDiNascitaLessThanEqual(LocalDate età);
    List<Dipendente> findByUser_Permission_Tipo(PermissionType permesso);


	
	
	
}
