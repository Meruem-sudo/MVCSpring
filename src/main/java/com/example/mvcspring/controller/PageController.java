package com.example.mvcspring.controller;

import java.net.BindException;
import java.time.LocalDate;

import com.example.mvcspring.entities.PermissionType;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.mvcspring.dto.RequestDipendenteDto;
import com.example.mvcspring.entities.Dipendente;
import com.example.mvcspring.entities.Persona;
import com.example.mvcspring.entities.User;
import com.example.mvcspring.services.DipendenteService;
import com.example.mvcspring.utility.Utility;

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

        model.addAttribute("permessi",dipService.findAllPerm());
		model.addAttribute("form", new RequestDipendenteDto());
		return "form";
	}
	
	
	@PostMapping("/new")
	public String create(@Validated @ModelAttribute("form") RequestDipendenteDto dto,BindingResult result ,Model model)
	{
		
		dipService.inserisciDto(dto);

		model.addAttribute("msg", "Dipendente inserito correttamente");
		return "home";
		
		
		
	}
	
	
	@GetMapping("/gestione")
	public String selectAll(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "2")int size,Model model)
	{
        Page<Dipendente> result = dipService.findAll(page,size);

        model.addAttribute("totalPages",result.getTotalPages());
		model.addAttribute("currentPage", page);
		model.addAttribute("items", result.getContent());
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
			
		model.addAttribute("msg", "Dipendente eliminato correttamente");
		return "home";
		
	}
	
	@GetMapping("/{id}/edit")
	public String editById(Model model, @PathVariable Long id)
	{
		Dipendente d=dipService.selectById(id);

        model.addAttribute("permessi",dipService.findAllPerm());
		model.addAttribute("form",Utility.parseDto(d)); //passo alla view form il dto
		return "form";
		
	}
	
	
	@PostMapping("/{idUser}/{id}/edit")
	public String editPersona(Model model,@ModelAttribute("form") RequestDipendenteDto dto)
	{
		
		System.out.println(dto);

		
		dipService.editPersona(dto);
		model.addAttribute("msg", "Dipendente modificato correttamente");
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
	
	
	@GetMapping("/searchemail")
	public String searchEmail(@ModelAttribute("email") String email, Model model)
	{	
			
		model.addAttribute("items", dipService.selectByEmail(email));
		return "gestione";
	}

    @GetMapping("/searchpermission")
    public String searchPermission(@ModelAttribute("permission") String permission, Model model)
    {

        model.addAttribute("items", dipService.findByPermission(PermissionType.valueOf(permission)));
        return "gestione";
    }
    @GetMapping("/searcheta")
    public String searchEta(@ModelAttribute("eta") int eta, Model model)
    {
        LocalDate now = LocalDate.now().minusYears(eta);
        model.addAttribute("items", dipService.findByDataDiNascitaBefore(now));
        return "gestione";
    }
	
	
}
