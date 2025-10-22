package com.example.mvcspring.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.example.mvcspring.entities.Ruolo;

public class RequestDipendenteDto {
	
	
	private String nome;
	
	private String cognome;
	
	private String cf;
	
	@DateTimeFormat(iso=DateTimeFormat.ISO.DATE)
	private LocalDate dataDiNascita;

	private double stipendio;
	
	@DateTimeFormat(iso=DateTimeFormat.ISO.DATE)
	private LocalDate dataDiAssunzione;
	
	private Ruolo tipoRuolo;

	
	private String email;
	
	private String username;
	
	private String password;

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "nome=" + nome + ", cognome=" + cognome + ", cf=" + cf + ", dataDiNascita="
				+ dataDiNascita + ", stipendio=" + stipendio + ", dataDiAssunzione=" + dataDiAssunzione + ", tipoRuolo="
				+ tipoRuolo + ", email=" + email + ", username=" + username + ", password=" + password + "]";
	}
	
	
	

}
