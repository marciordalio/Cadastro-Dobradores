package com.essencials.CadastroDeDobradores.Dobradores;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dobrador")
public class DobradorController {


    private DobradorService dobradorService;

    public DobradorController(DobradorService dobradorService) {
        this.dobradorService = dobradorService;
    }

    //TODO ajustar
    @GetMapping("/boasVindas")
    public String boasVindas(){
        return "Hello World";
    }

    @PostMapping("/criarDobrador")
    public ResponseEntity<String> criarDobrador(@RequestBody DobradorDTO dobrador){
        DobradorDTO novoDobrador = dobradorService.criarDobrador(dobrador);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(String.format("Dobrador %s, com id: %d foi criado com sucesso", novoDobrador.getNome(), novoDobrador.getId()));
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<DobradorDTO> listarDobradorPorId(@PathVariable Long id){
        DobradorDTO dobradorDTO = dobradorService.listarDobradorPorId(id);
        return ResponseEntity.ok(dobradorDTO);
    }


    //TODO ajustar
    @GetMapping("/listar")
    public List<DobradorDTO> listarDobradores(){
        return dobradorService.listarDobradores();
    }

    @DeleteMapping("/deletaDobradorPorId/{id}")
    public ResponseEntity<String> deletaDobradorPorId(@PathVariable Long id){

        dobradorService.deletaDobradorPorId(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(String.format("O dobrador com id: %d foi deletado com sucesso", id));
    }

    @PutMapping("/atualizarDobrador/{id}")
    public ResponseEntity<String> atualizarDobradorPorId(@RequestBody DobradorDTO dobrador, @PathVariable Long id){
        DobradorDTO dobradorAtualizado = dobradorService.atualizarDobradorPorId(dobrador,id);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(String.format("O dobrador %s foi atualizado com sucesso!", dobradorAtualizado.getNome()));
    }
}
