package com.essencials.CadastroDeDobradores.Dobradores;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DobradorService {

    private DobradorRepository dobradorRepository;
    private DobradorMapper dobradorMapper;


    public DobradorService(DobradorRepository dobradorRepository, DobradorMapper dobradorMapper) {
        this.dobradorRepository = dobradorRepository;
        this.dobradorMapper = dobradorMapper;
    }

    public List<DobradorDTO> listarDobradores(){
        List<DobradorModel> dobradorModel = dobradorRepository.findAll();
         return dobradorModel.stream().map(dobradorMapper::map).toList();
    }

    public DobradorDTO listarDobradorPorId(long id) {
         Optional<DobradorModel> dobrador = dobradorRepository.findById(id);
          return dobrador.map(dobradorMapper::map).orElse(null);
    }

    public DobradorDTO criarDobrador(DobradorDTO dobrador){

        DobradorModel dobradorModel = dobradorMapper.map(dobrador);
        dobradorRepository.save(dobradorModel);

        return dobradorMapper.map(dobradorModel);
    }

    public void deletaDobradorPorId(long id) {
        dobradorRepository.deleteById(id);
    }

    public DobradorDTO atualizarDobradorPorId(DobradorDTO dobrador, Long id){

        Optional<DobradorModel> dobradorExistente = dobradorRepository.findById(id);

        if (dobradorExistente.isEmpty()){
            return null;
        }

        DobradorModel dobradorAtualizado = dobradorMapper.map(dobrador);
        dobradorAtualizado.setId(id);

        dobradorRepository.save(dobradorAtualizado);
        return dobradorMapper.map(dobradorAtualizado);


    }
}