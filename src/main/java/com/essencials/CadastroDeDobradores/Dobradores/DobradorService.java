package com.essencials.CadastroDeDobradores.Dobradores;


import com.essencials.CadastroDeDobradores.Exceptions.DobradorNaoEncontradoException;
import com.essencials.CadastroDeDobradores.Missoes.MissaoDTO;
import com.essencials.CadastroDeDobradores.Missoes.MissaoMapper;
import com.essencials.CadastroDeDobradores.Missoes.MissaoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DobradorService {

    private final DobradorRepository dobradorRepository;
    private final DobradorMapper dobradorMapper;
    private final MissaoService missaoService;
    private final MissaoMapper missaoMapper;

    public DobradorService(DobradorRepository dobradorRepository, DobradorMapper dobradorMapper, MissaoService missaoService, MissaoMapper missaoMapper) {
        this.dobradorRepository = dobradorRepository;
        this.dobradorMapper = dobradorMapper;
        this.missaoService = missaoService;
        this.missaoMapper = missaoMapper;
    }


    public List<DobradorDTO> listarDobradores(){
        List<DobradorModel> dobradorModel = dobradorRepository.findAll();
         return dobradorModel.stream().map(dobradorMapper::map).toList();
    }

    public DobradorDTO listarDobradorPorId(long id) {
         Optional<DobradorModel> dobrador = dobradorRepository.findById(id);
          return dobrador.map(dobradorMapper::map).orElseThrow(()-> new DobradorNaoEncontradoException(id));
    }

    public DobradorDTO criarDobrador(DobradorDTO dobrador){

        DobradorModel dobradorModel = dobradorMapper.map(dobrador);
        dobradorRepository.save(dobradorModel);

        return dobradorMapper.map(dobradorModel);
    }

    public void deletaDobradorPorId(Long id) throws DobradorNaoEncontradoException {
        if (listarDobradorPorId(id) == null){
            throw new DobradorNaoEncontradoException(id);
        }

        dobradorRepository.deleteById(id);
    }

    public DobradorDTO atualizarDobradorPorId(DobradorDTO dobrador, Long id){

        Optional<DobradorModel> dobradorExistente = dobradorRepository.findById(id);
        dobradorExistente.orElseThrow(()-> new DobradorNaoEncontradoException(id));

        DobradorModel dobradorAtualizado = dobradorMapper.map(dobrador);
        dobradorAtualizado.setId(id);

        Long idMissaoModel = dobrador.getMissao().getId();

        if (idMissaoModel != null){
            MissaoDTO missao =  missaoService.listarMissoesPorId(idMissaoModel);
            dobradorAtualizado.setMissao(missaoMapper.map(missao));
        }else {
            dobradorAtualizado.setMissao(null);
        }

        dobradorRepository.save(dobradorAtualizado);
        return dobradorMapper.map(dobradorAtualizado);


    }
}