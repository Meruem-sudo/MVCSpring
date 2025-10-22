package com.example.mvcspring.controller;

import java.net.BindException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.mvcspring.dto.RequestDipendenteDto;
import com.example.mvcspring.entities.Dipendente;
import com.example.mvcspring.entities.Persona;
import com.example.mvcspring.services.DipendenteService;

@Controller
public class PageController {

	
	private final DipendenteService dipService;
	
	public PageController(DipendenteService dipService)
	{
		this.dipService=dipService;
	}
	
	

	@GetMapping("/")
	public String root()
	{
		return "redirect:home";
	}
	
	
	@GetMapping("/home")
	public String home()
	{
		return "home"; //richiama la view la pag. html
	}
	
	
	@GetMapping("/new")
	public String create(Model model)
	{
		model.addAttribute("form", new RequestDipendenteDto());
		return "form";
	}
	
	
	@PostMapping("/new")
	public String create(@Validated @ModelAttribute("form") RequestDipendenteDto dto,BindingResult result ,Model model)
	{	
		
		System.out.println(dto);
		
		dipService.inserisciDto(dto);
		
		model.addAttribute("msg", "Dipendente inserito correttamente");
		return "home";
		
		
		
	}
	
	
	@GetMapping("/gestione")
	public String selectAll(Model model)
	{
		for (Dipendente d : dipService.selectAll()) {
			System.out.println(d);
		}
		
		
		model.addAttribute("items", dipService.selectAll());
		return "gestione";
	}
	
	
	@GetMapping("/{id}/view")
	public String selectById(Model model, @PathVariable Long id)
	{
			
			model.addAttribute("item", dipService.selectById(id));
			return "visualizza";
		
	}
	
	
	@GetMapping("/{id}/delete")
	public String deleteById(Model model, @PathVariable Long id)
	{
		dipService.deleteById(id);
			
		model.addAttribute("msg", "Persona eliminata correttamente");
		return "home";
		
	}
	
	@GetMapping("/{id}/edit")
	public String editById(Model model, @PathVariable Long id)
	{
		Persona p=dipService.selectById(id);
			
		
		model.addAttribute("form", p);
		return "form";
		
	}
	
	
	@PostMapping("/{id}/edit")
	public String editPersona(Model model,@ModelAttribute("form") Dipendente p )
	{
		
		dipService.editPersona(p);
		model.addAttribute("msg", "Persona modificata correttamente");
		return "home";
		
	}
	
	
	
	@GetMapping("/search")
	public String search(@ModelAttribute("cf") String cf, Model model)
	{	
			
		model.addAttribute("item", dipService.selectByCf(cf));
		return "visualizza";
	}
	
	
	
	@GetMapping("/searchstipendio")
	public String searchStipendio(@ModelAttribute("stipendio") Double stipendio, Model model)
	{	
			
		model.addAttribute("items", dipService.selectByStipendio(stipendio));
		return "gestione";
	}
	
	
	
	
}
