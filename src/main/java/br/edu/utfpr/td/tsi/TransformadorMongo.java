package br.edu.utfpr.td.tsi;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.edu.utfpr.td.tsi.biblioteca.etl.Transformador;
import br.edu.utfpr.td.tsi.model.Orientacao;
import br.edu.utfpr.td.tsi.model.OrientacaoRepository;
import br.edu.utfpr.td.tsi.model.Trabalho;

@Component
public class TransformadorMongo extends Transformador<Orientacao, Orientacao>{
    @Autowired
    OrientacaoRepository orientacaoRepository;
    
    @Override
    public Orientacao transformar(Orientacao orientacao) {
        System.out.println("Transformando dados do MongoDB...");
        boolean dataDefesaIdentificada = orientacao.getDataDefesa() != null 
                                      && !orientacao.getDataDefesa().isEmpty() 
                                      && !orientacao.getDataDefesa().equals("não definida");

        if (orientacao.getDataDefesa().contains("-") || orientacao.getDataDefesa() == null || orientacao.getDataDefesa().isEmpty()) {
            orientacao.setDataDefesa("não definida");
        }

        if (dataDefesaIdentificada) {
            Trabalho trabalho = orientacao.getTrabalho();
            if (trabalho != null) {
                trabalho.setNivel("TCC2");
                System.out.println("Nível do trabalho ajustado para TCC2 para orientação: " + orientacao.getId());
            }
        }
        
        return orientacao;
    }

    @Override
    public List<Orientacao> transformar(List<Orientacao> orientacoes) {
        System.out.println("Transformando lista de orientações do MongoDB...");
        for (Orientacao orientacao : orientacoes) {
            transformar(orientacao);
        }
        return orientacoes;
    }
    
}
