package br.edu.utfpr.td.tsi;


import java.util.List;

import br.edu.utfpr.td.tsi.biblioteca.etl.Transformador;
import br.edu.utfpr.td.tsi.model.Orientacao;
import br.edu.utfpr.td.tsi.model.Trabalho;

public class TransformadorJson extends Transformador<Orientacao, Orientacao> {
    @Override
    public Orientacao transformar(Orientacao orientacao) {
        System.out.println("Transformando dados...");
        boolean dataDefesaIdentificada = orientacao.getDataDefesa() != null 
                                      && !orientacao.getDataDefesa().isEmpty() 
                                      && !orientacao.getDataDefesa().equals("-")
                                      && !orientacao.getDataDefesa().equals("não definida");

        if (orientacao.getDataDefesa().contains("-") || orientacao.getDataDefesa() == null || orientacao.getDataDefesa().isEmpty()) {
			orientacao.setDataDefesa("não definida");
		}

        if (dataDefesaIdentificada) {
            Trabalho trabalho = orientacao.getTrabalho();
            if (trabalho != null) {
                trabalho.setNivel("TCC2");
                System.out.println("Nível do trabalho ajustado para TCC2");
            }
        }
        return orientacao;
    }
    public List<Orientacao> transformar(List<Orientacao> orientacoes) {
        System.out.println("Transformando lista de orientações...");
        for (Orientacao orientacao : orientacoes) {
            transformar(orientacao);
        }
        return orientacoes;
    }

}
