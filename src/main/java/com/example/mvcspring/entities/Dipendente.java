package com.example.mvcspring.entities;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;



import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="dipendenti")
public class Dipendente extends Persona{
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
	@Column(name="stipendio", nullable=false)
	private double stipendio;
	
	
	@Column(name="data_di_assunzione",nullable=false)
	@DateTimeFormat(iso=DateTimeFormat.ISO.DATE) //per il binding da form
	private LocalDate dataDiAssunzione;
	
	
	@Enumerated(EnumType.STRING)
	@Column(name="ruolo",nullable=false)
	private Ruolo tipoRuolo;

	
	
	@OneToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST,CascadeType.MERGE,CascadeType.REMOVE})
	@JoinColumn(name="user_id", nullable=false, foreignKey = 
	@ForeignKey(name="fk_dipendente_user")) 
	private User user; 
	
	


	


	public Dipendente()
	{
		
	}

	public Dipendente(String nome, String cognome, String cf, LocalDate dataDiNascita, double stipendio,
			LocalDate dataDiAssunzione, Ruolo tipoRuolo, User user) {
		super(nome, cognome, cf, dataDiNascita);
		this.stipendio = stipendio;
		this.dataDiAssunzione = dataDiAssunzione;
		this.tipoRuolo = tipoRuolo;
		this.user = user;
	}


	public User getUser() {
		return user;
	}


	public void setUser(User user) {
		this.user = user;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public double getStipendio() {
		return stipendio;
	}


	public void setStipendio(double stipendio) {
		this.stipendio = stipendio;
	}


	public LocalDate getDataDiAssunzione() {
		return dataDiAssunzione;
	}


	public void setDataDiAssunzione(LocalDate dataDiAssunzione) {
		this.dataDiAssunzione = dataDiAssunzione;
	}


	public Ruolo getTipoRuolo() {
		return tipoRuolo;
	}


	public void setTipoRuolo(Ruolo tipoRuolo) {
		this.tipoRuolo = tipoRuolo;
	}


	@Override
	public String toString() {
		return super.toString()+" id=" + id + ", stipendio=" + stipendio + ", dataDiAssunzione=" + dataDiAssunzione
				+ ", tipoRuolo=" + tipoRuolo + "]";
	}
	
	
	
	
	

}
