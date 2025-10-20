package com.example.mvcspring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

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
        model.addAttribute("form", new Persona());
        return "forminsert";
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

        System.out.println("id"+id);
        Persona p=persService.selectById(id);

        System.out.println("ID-->"+p);

        if(p!=null) {

            model.addAttribute("item", p);
            return "visualizza";

        } else
        {
            model.addAttribute("msg", "Persona non trovata");
            return "error";
        }

    }





}
