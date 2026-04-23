package br.edu.utfpr.td.tsi;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import br.edu.utfpr.td.tsi.biblioteca.etl.Carregador;
import br.edu.utfpr.td.tsi.model.Orientacao;

@Component
public class CarregadorJson extends Carregador<Orientacao> {

    private static final String OUTPUT_FILE = "saida.json";
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final List<Orientacao> orientacoes = new ArrayList<>();

    @Override
    public void carregar(Orientacao item) {
        orientacoes.add(item);
    }

    @Override
    public void carregar(List<Orientacao> items) {
        orientacoes.addAll(items);
        salvar();
    }

    public void salvar() {
        try (FileWriter writer = new FileWriter(OUTPUT_FILE)) {
            gson.toJson(orientacoes, writer);
            System.out.println("Dados salvos em " + OUTPUT_FILE);
        } catch (IOException e) {
            System.err.println("Erro ao salvar JSON: " + e.getMessage());
        }
    }

}
