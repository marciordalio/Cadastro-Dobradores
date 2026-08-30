package com.essencials.CadastroDeDobradores.Missoes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//TODO ajustar para encaixar RESPONSE ENTITY
@RestController
@RequestMapping("/missao")
public class MissaoController {

    private final MissaoService missaoService;

    public MissaoController(MissaoService missaoService) {
        this.missaoService = missaoService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<MissaoDTO>> listarmissoes(){
        return ResponseEntity.ok(missaoService.listarmissoes());
    }

    @GetMapping("/listarPorId/{id}")
    public ResponseEntity<MissaoDTO> listarMissoesPorId(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(missaoService.listarMissoesPorId(id));
    }


    @PostMapping("/criarMissao")
    public ResponseEntity<String> criarMissao(@RequestBody MissaoDTO missaoDTO){
        MissaoDTO missao = missaoService.criarMissao(missaoDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(String.format("Missão %s criada com sucesso", missao.getNome()));
    }

    @PutMapping("/alterarMissaoId/{id}")
    public ResponseEntity<String> alterarMissaoPorId(@PathVariable Long id, @RequestBody MissaoDTO missaoDTO){
        MissaoDTO missao = missaoService.alterarMissaoPorId(missaoDTO, id);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(String.format("Missão %s alterada com suceso", missao.getNome()));
    }

    @DeleteMapping("/deletaMissaoPorId/{id}")
    public ResponseEntity<String> deletaMissaoPorId(@PathVariable Long id){
        missaoService.deletaMissaoPorId(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(String.format("Missão com id %s deletada com sucesso", id));
    }
}