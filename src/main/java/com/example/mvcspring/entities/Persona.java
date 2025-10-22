package com.example.mvcspring.entities;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Table;

@MappedSuperclass
public class Persona {
	
	
	@Column(name="nome", nullable=false)
	private String nome;
	
	@Column(name="cognome", nullable=false)
	private String cognome;
	
	@Column(name="codice_fiscale", nullable=false, unique=true)
	private String cf;
	
	
	
	@Column(name="data_di_nascita",nullable=false)
	@DateTimeFormat(iso=DateTimeFormat.ISO.DATE) //per il binding da form
	private LocalDate dataDiNascita;

	public Persona()
	{
		
	}

	public Persona(String nome, String cognome, String cf, LocalDate dataDiNascita) {
		this.nome = nome;
		this.cognome = cognome;
		this.cf = cf;
		this.dataDiNascita = dataDiNascita;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getCf() {
		return cf;
	}

	public void setCf(String cf) {
		this.cf = cf;
	}

	public LocalDate getDataDiNascita() {
		return dataDiNascita;
	}

	public void setDataDiNascita(LocalDate dataDiNascita) {
		this.dataDiNascita = dataDiNascita;
	}

	@Override
	public String toString() {
		return "nome=" + nome + ", cognome=" + cognome + ", cf=" + cf + ", dataDiNascita=" + dataDiNascita
				+ "]";
	}

	
	
	
	
	
	
	
	

}
