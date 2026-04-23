package br.edu.utfpr.td.tsi;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;

import br.edu.utfpr.td.tsi.biblioteca.etl.Extrator;
import br.edu.utfpr.td.tsi.model.Orientacao;

public class ExtratorJson extends Extrator<Orientacao> {
    @Override
    public List<Orientacao> extrair() {
        System.out.println("Extraindo dados do formato JSON...");

        List<Orientacao> orientacoes = new ArrayList<>();
        Gson gson = new Gson();

        try (FileReader reader = new FileReader("orientacoes.json")) {
            JsonElement element = JsonParser.parseReader(reader);

            if (element.isJsonArray()) {
                orientacoes = gson.fromJson(element, new TypeToken<List<Orientacao>>(){}.getType());
            } else if (element.isJsonObject()) {
                Orientacao orientacao = gson.fromJson(element, Orientacao.class);
                orientacoes.add(orientacao);
            } else {
                throw new IllegalStateException("Formato de JSON inesperado: " + element);
            }

        } catch (IOException e) {
            System.err.println("Erro ao ler arquivo orientacoes.json: " + e.getMessage());
        }

        return orientacoes;
    }
}
