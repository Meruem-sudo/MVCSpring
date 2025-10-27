package com.example.mvcspring.repositories;

import com.example.mvcspring.entities.Permission;
import com.example.mvcspring.entities.PermissionType;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mvcspring.entities.Dipendente;
import com.example.mvcspring.entities.User;

import java.util.List;


public interface IUserRepository extends JpaRepository<User, Long>{
	
	
	
	User findByEmail(String email);
    User findByPermission(Permission permesso);

}
