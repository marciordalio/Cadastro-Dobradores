package com.essencials.CadastroDeDobradores.Dobradores;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dobrador")
public class DobradorController {


    @GetMapping("/boasVindas")
    public String boasVindas(){
        return "Hello World";
    }


    @PostMapping("/criarDobrador")
    public String criarDobrador(){
        return "criar dobrador";
    }

    @GetMapping("/listarDobradorPorId")
    public String listarDobradorPorId(){
        return "dobrador por id";
    }


    @GetMapping("/listar")
    public String listarDobradores(){
        return "todos dobradores";
    }

    @PutMapping("/atualizarDobradorPorId")
    public String atualizarDobradorPorId(){
        return "alterar dobrador por id";
    }

    @DeleteMapping("/deleteDobradorPorId")
    public String deletarDobradorPorid(){
        return "delete por id";
    }


}
