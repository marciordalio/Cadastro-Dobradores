package com.essencials.CadastroDeDobradores.Missoes;

import com.essencials.CadastroDeDobradores.Dobradores.DobradorRepository;
import com.essencials.CadastroDeDobradores.Exceptions.MissaoNaoEncontrada;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MissaoService {

    private MissaoRepository missaoRepository;
    private MissaoMapper missaoMapper;

    public MissaoService(MissaoRepository missaoRepository, MissaoMapper missaoMapper, DobradorRepository dobradorRepository) {
        this.missaoRepository = missaoRepository;
        this.missaoMapper = missaoMapper;
    }

    public List<MissaoDTO> listarmissoes(){
        List<MissaoModel> missaoModel = missaoRepository.findAll();
        return missaoModel.stream().map(missaoMapper::map).toList();
    }

    public MissaoDTO listarMissoesPorId(Long id){
        MissaoModel missaoModel = missaoRepository
                .findById(id)
                .orElse(null);

        return missaoMapper.map(missaoModel);
    }

    public MissaoDTO criarMissao(MissaoDTO missao){
        MissaoModel missaoModel = missaoMapper.map(missao);
        missaoRepository.save(missaoModel);
        return missaoMapper.map(missaoModel);
    }

    public MissaoDTO alterarMissaoPorId(MissaoDTO missao, Long id){

       missaoRepository.findById(id).orElseThrow(()-> new MissaoNaoEncontrada(id));

        MissaoModel missaoModel = missaoMapper.map(missao);
        missaoModel.setId(id);
        missaoRepository.save(missaoModel);

        return missaoMapper.map(missaoModel);
    }

    public void deletaMissaoPorId(Long id){
        missaoRepository.deleteById(id);
    }
}
