package com.essencials.CadastroDeDobradores.Dobradores;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dobrador")
public class DobradorController {


    private DobradorService dobradorService;

    public DobradorController(DobradorService dobradorService) {
        this.dobradorService = dobradorService;
    }

    @GetMapping("/boasVindas")
    public String boasVindas(){
        return "Hello World";
    }


    @PostMapping("/criarDobrador")
    public String criarDobrador(){
        return "criar dobrador";
    }

    @GetMapping("/listar/{id}")
    public DobradorModel listarDobradorPorId(@PathVariable long id){
        return dobradorService.listarDobradorPorId(id);
    }


    @GetMapping("/listar")
    public List<DobradorModel> listarDobradores(){
        return dobradorService.listarDobradores();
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
