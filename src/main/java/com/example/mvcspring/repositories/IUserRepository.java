package com.example.mvcspring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mvcspring.entities.User;


public interface IUserRepository extends JpaRepository<User, Long>{
	
	

}
