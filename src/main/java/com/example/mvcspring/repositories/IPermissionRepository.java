package com.example.mvcspring.repositories;

import com.example.mvcspring.entities.PermissionType;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mvcspring.entities.Permission;

import java.util.List;

public interface IPermissionRepository extends JpaRepository<Permission, Long>{


    Permission findByTipo(PermissionType permesso);

	
	
}
