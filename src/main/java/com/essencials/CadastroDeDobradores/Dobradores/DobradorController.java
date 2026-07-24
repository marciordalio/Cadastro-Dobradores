package com.essencials.CadastroDeDobradores.Dobradores;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class DobradorController {


    @GetMapping("/boasVindas")
    public String boasVindas(){
        return "Hello World";
    }

}
