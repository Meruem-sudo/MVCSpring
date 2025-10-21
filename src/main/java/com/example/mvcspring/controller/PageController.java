package com.example.mvcspring.controller;

import com.example.mvcspring.exceptions.GlobalExceptionHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.mvcspring.entities.Persona;
import com.example.mvcspring.services.PersonaService;

import java.sql.SQLException;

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
        return "home";
    }


    @GetMapping("/new")
    public String create(Model model)
    {
        model.addAttribute("form", new Persona());
        return "form";
    }


    @PostMapping("/new")
    public String create(@ModelAttribute("form") Persona p, Model model)
    {


        //System.out.println(p);
        Persona pnew=persService.inserisciPersona(p);
        System.out.println(pnew);

        model.addAttribute("msg", "Benvenuto: ");
        model.addAttribute("pers", pnew);

        return "home";
    }


    @GetMapping("/gestione")
    public String selectAll(Model model)
    {
        model.addAttribute("items", persService.selectAll());
        return "gestione";
    }


    @GetMapping("/{id}/view")
    public String selectById(Model model, @PathVariable Integer id)
    {
        model.addAttribute("item", persService.selectById(id));
        return "visualizza";

    }


    @GetMapping("/{id}/delete")
    public String deleteById(Model model, @PathVariable Integer id)
    {
        persService.deleteById(id);
        model.addAttribute("msg", "Persona eliminata correttamente");
        return "home";



    }




    @GetMapping("/search")
    public String search(@ModelAttribute("cf") String cf, Model model)
    {

        model.addAttribute("item", persService.selectByCf(cf));
        return "visualizza";
    }

    @GetMapping("/{id}/modify")
    public String modifyById(Model model, @PathVariable Integer id)
    {
        model.addAttribute("form", persService.selectById(id));
        return "form";

    }

    @PostMapping("/{id}/submitModify")
    public String modify(@PathVariable Integer id,@ModelAttribute("form") Persona p, Model model)
    {
        p.setId(id);
        Persona pnew = persService.inserisciPersona(p);
        model.addAttribute("msg", "Persona modificata correttamente");
        return "home";
    }

}
