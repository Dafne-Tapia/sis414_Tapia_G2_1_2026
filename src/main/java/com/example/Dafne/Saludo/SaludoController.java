package com.example.Dafne.Saludo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/saludo")
public class SaludoController {

    @GetMapping
    public String saludo() {
        return "Hola Mundo!!!";
    }
}
