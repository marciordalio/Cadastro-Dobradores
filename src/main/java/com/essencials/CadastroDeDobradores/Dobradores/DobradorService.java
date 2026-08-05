package com.essencials.CadastroDeDobradores.Dobradores;


import com.essencials.CadastroDeDobradores.Missoes.MissoesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DobradorService {

    private DobradorRepository dobradorRepository;

    public DobradorService(DobradorRepository dobradorRepository) {
        this.dobradorRepository = dobradorRepository;
    }

    public List<DobradorModel> listarDobradores(){
        return dobradorRepository.findAll();
    }

}
