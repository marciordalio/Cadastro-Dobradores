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
    public DobradorModel criarDobrador(@RequestBody DobradorModel dobrador){
        return dobradorService.criarDobrador(dobrador);
    }

    @GetMapping("/listar/{id}")
    public DobradorModel listarDobradorPorId(@PathVariable long id){
        return dobradorService.listarDobradorPorId(id);
    }

    @GetMapping("/listar")
    public List<DobradorModel> listarDobradores(){
        return dobradorService.listarDobradores();
    }

    @DeleteMapping("/deletaDobradorPorId/{id}")
    public void deletaDobradorPorId(@PathVariable long id){
         dobradorService.deletaDobradorPorId(id);
    }

    @PutMapping("/atualizarDobrador/{id}")
    public DobradorModel atualizarDobradorPorId(@RequestBody DobradorModel dobrador, @PathVariable Long id){
        return dobradorService.atualizarDobradorPorId(dobrador,id);
    }
}
