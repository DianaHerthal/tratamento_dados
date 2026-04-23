package br.edu.utfpr.td.tsi;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.edu.utfpr.td.tsi.biblioteca.etl.Extrator;
import br.edu.utfpr.td.tsi.model.Orientacao;
import br.edu.utfpr.td.tsi.model.OrientacaoRepository;

@Component
public class ExtratorMongo extends Extrator<Orientacao> {
    @Autowired
    private OrientacaoRepository orientacaoRepository;
    
    @Override
    public List<Orientacao> extrair() {
        System.out.println("Extraindo dados do MongoDB...");
        return orientacaoRepository.findAll();
    }
}