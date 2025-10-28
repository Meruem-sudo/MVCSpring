package com.example.mvcspring.controller;

import com.example.mvcspring.dto.RequestDipendenteDto;
import com.example.mvcspring.entities.Dipendente;
import com.example.mvcspring.services.DipendenteService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/gestione")
public class RestControllerDipendenti
{
    private final DipendenteService dipService;

    public RestControllerDipendenti(DipendenteService dipService)
    {
        this.dipService = dipService;
    }
    @GetMapping
    public List<RequestDipendenteDto> selectAll()
    {

        return dipService.selectAll();
    }
}