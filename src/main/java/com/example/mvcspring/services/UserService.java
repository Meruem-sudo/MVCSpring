package com.example.mvcspring.services;

import com.example.mvcspring.entities.Dipendente;
import com.example.mvcspring.entities.User;
import com.example.mvcspring.repositories.IDipendenteRepository;
import com.example.mvcspring.repositories.IUserRepository;
import jakarta.persistence.EntityNotFoundException;

public class UserService {

    private final IUserRepository userRepo;


    public UserService(IUserRepository userRepo)
    {

        this.userRepo=userRepo;
    }
    public User findByEmail(String email)
    {
        User u = userRepo.findByEmail(email);
        if(u!=null)
            return u;
        else
            throw new EntityNotFoundException("Persona con la seguente email:"+ email +" non trovata");
    }

}
