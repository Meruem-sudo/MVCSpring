package com.example.mvcspring.exceptions;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.persistence.EntityNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(EntityNotFoundException.class)
    public String handlerEntityNotFoundException(EntityNotFoundException e, Model model)
    {
        model.addAttribute("msg", e.getMessage());
        return "error";

    }


    @ExceptionHandler(IllegalArgumentException.class)
    public String handlerIllegalArgumentException(IllegalArgumentException e, Model model)
    {
        model.addAttribute("msg", e.getMessage());
        return "error";

    }







}
