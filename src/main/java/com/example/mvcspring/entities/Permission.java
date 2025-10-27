package com.example.mvcspring.entities;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="permessi")
public class Permission {

	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
	@Enumerated(EnumType.STRING)
	@Column(name="permission_type",nullable=false)
	private PermissionType tipo;
	
	//l'entità viene associata a più istanze dell'altra entità (User)
	@OneToMany(mappedBy = "permission")
	private Set<User> users;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public PermissionType getTipo() {
		return tipo;
	}

	public void setTipo(PermissionType tipo) {
		this.tipo = tipo;
	}

	public Set<User> getUsers() {
		return users;
	}

	public void setUsers(Set<User> users) {
		this.users = users;
	}

    @Override
    public String toString() {
        return "Permission{" +
                "id=" + id +
                ", tipo=" + tipo +
                '}';
    }
}
