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

import com.example.mvcspring.entities.Dipendente;
import com.example.mvcspring.entities.Persona;
import com.example.mvcspring.services.PersonaService;

@Controller
public class PageController {

	
	private final PersonaService persService;
	
	public PageController(PersonaService persService)
	{
		this.persService=persService;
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
		model.addAttribute("form", new Dipendente());
		return "form";
	}
	
	
	@PostMapping("/new")
	public String create(@Validated @ModelAttribute("form") Dipendente d,BindingResult result ,Model model)
	{	
		Dipendente dip;
		System.out.println(d);
		if(result.hasErrors()) {
			model.addAttribute("msg", "Inserimento non riuscito!");
			return "error";}
		else {
		
		try {
			dip = persService.inserisciDipendente(d);
			model.addAttribute("msg", "Benvenuto: ");
			model.addAttribute("pers", dip);
			
		} catch (BindException e) {
			
			e.getMessage();
		}
		
		return "home";
		
		}
		
	}
	
	
	@GetMapping("/gestione")
	public String selectAll(Model model)
	{
		model.addAttribute("items", persService.selectAll());
		return "gestione";
	}
	
	
	@GetMapping("/{id}/view")
	public String selectById(Model model, @PathVariable Long id)
	{
			
			model.addAttribute("item", persService.selectById(id));
			return "visualizza";
		
	}
	
	
	@GetMapping("/{id}/delete")
	public String deleteById(Model model, @PathVariable Long id)
	{
		persService.deleteById(id);
			
		model.addAttribute("msg", "Dipendente eliminato correttamente");
		return "home";
		
	}
	
	@GetMapping("/{id}/edit")
	public String editById(Model model, @PathVariable Long id)
	{
		Dipendente p=persService.selectById(id);
			
		
		model.addAttribute("form", p);
		return "form";
		
	}
	
	
	@PostMapping("/{id}/edit")
	public String editPersona(Model model,@ModelAttribute("form") Dipendente p )
	{
		
		persService.editPersona(p);
		model.addAttribute("msg", "Dipendente modificato correttamente");
		return "home";
		
	}
	
	
	
	@GetMapping("/search")
	public String search(@ModelAttribute("cf") String cf, Model model)
	{	
			
		model.addAttribute("item", persService.selectByCf(cf));
		return "visualizza";
	}
    @GetMapping("/searchStipendio")
    public String searchStipendio(@ModelAttribute("stipendio") Double stipendio, Model model)
    {

        model.addAttribute("item", persService.findByStipendio(stipendio));
        return "visualizza_stipendio";
    }
	
	
}
