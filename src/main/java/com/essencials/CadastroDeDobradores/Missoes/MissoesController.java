package com.essencials.CadastroDeDobradores.Missoes;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/missoes")
public class MissoesController {

    @GetMapping("/listar")
    public String listarmissoes(){
        return "missoes";
    }

    @GetMapping("/listarPorId")
    public String listarMissoesPorId(){
        return "missao";
    }

    @PostMapping("/criarMissao")
    public String criarMissao(){
        return "criar missao";
    }

    @PutMapping("/alterarMissaoId")
    public String alterarMissaoPorId(){
        return "alterando missao por id";
    }

    @DeleteMapping("/deletaMissaoPorId")
    public String deletaMissaoPorId(){
        return "deleta missao por id";
    }
}