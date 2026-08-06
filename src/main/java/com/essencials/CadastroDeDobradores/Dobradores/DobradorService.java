package com.essencials.CadastroDeDobradores.Dobradores;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DobradorService {

    private DobradorRepository dobradorRepository;

    public DobradorService(DobradorRepository dobradorRepository) {
        this.dobradorRepository = dobradorRepository;
    }

    public List<DobradorModel> listarDobradores(){
        return dobradorRepository.findAll();
    }


    public DobradorModel listarDobradorPorId(long id) {
         Optional<DobradorModel> dobrador = dobradorRepository.findById(id);
         return dobrador.orElse(null);
    }

    public DobradorModel criarDobrador(DobradorModel dobrador){
        return dobradorRepository.save(dobrador);
    }

}
