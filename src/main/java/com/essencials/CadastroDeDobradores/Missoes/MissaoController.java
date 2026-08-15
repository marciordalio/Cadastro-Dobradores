package com.essencials.CadastroDeDobradores.Missoes;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/missao")
public class MissaoController {

    private MissaoService missaoService;

    public MissaoController(MissaoService missaoService) {
        this.missaoService = missaoService;
    }

    @GetMapping("/listar")
    public List<MissaoDTO> listarmissoes(){
        return missaoService.listarmissoes();
    }

    @GetMapping("/listarPorId/{id}")
    public MissaoDTO listarMissoesPorId(@PathVariable Long id){
        return missaoService.listarMissoesPorId(id);
    }

    @PostMapping("/criarMissao")
    public MissaoDTO criarMissao(@RequestBody MissaoDTO missaoDTO){
        return missaoService.criarMissao(missaoDTO);
    }

    @PutMapping("/alterarMissaoId/{id}")
    public MissaoDTO alterarMissaoPorId(@PathVariable Long id, @RequestBody MissaoDTO missaoDTO){
        return missaoService.alterarMissaoPorId(missaoDTO, id);
    }

    @DeleteMapping("/deletaMissaoPorId/{id}")
    public void deletaMissaoPorId(@PathVariable Long id){
         missaoService.deletaMissaoPorId(id);
    }
}