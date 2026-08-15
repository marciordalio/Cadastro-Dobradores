package com.essencials.CadastroDeDobradores.Missoes;
import com.essencials.CadastroDeDobradores.Dobradores.DobradorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

        Optional<MissaoModel> missaoExistente = missaoRepository.findById(id);

        if (missaoExistente == null){
            return null;
        }

        MissaoModel missaoModel = missaoMapper.map(missao);
        missaoModel.setId(id);
        missaoRepository.save(missaoModel);

        return missaoMapper.map(missaoModel);
    }

    public void deletaMissaoPorId(Long id){
        missaoRepository.deleteById(id);
    }
}
