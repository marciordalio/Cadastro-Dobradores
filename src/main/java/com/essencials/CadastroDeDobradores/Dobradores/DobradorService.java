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

    public List<DobradorModel> listarDobradores(){
        return dobradorRepository.findAll();
    }


    public DobradorModel listarDobradorPorId(long id) {
         Optional<DobradorModel> dobrador = dobradorRepository.findById(id);
         return dobrador.orElse(null);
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
        if (!dobradorRepository.existsById(id)){
            return null;
        }

        dobrador.setId(id);

        DobradorModel dobradorModel = dobradorMapper.map(dobrador);
        dobradorRepository.save(dobradorModel);

        return dobradorMapper.map(dobradorModel);

    }
}