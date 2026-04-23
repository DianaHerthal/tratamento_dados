package br.edu.utfpr.td.tsi;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.edu.utfpr.td.tsi.biblioteca.etl.Carregador;
import br.edu.utfpr.td.tsi.model.Orientacao;
import br.edu.utfpr.td.tsi.model.OrientacaoRepository;

@Component
public class CarregadorMongo extends Carregador<Orientacao> {
    @Autowired
    private OrientacaoRepository orientacaoRepository;  
    
    
    @Override
    public void carregar(Orientacao orientacao) {
        orientacaoRepository.save(orientacao);
    }

    @Override
    public void carregar(List<Orientacao> orientacoes) {
        orientacaoRepository.saveAll(orientacoes);
    }
}
