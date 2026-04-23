package br.edu.utfpr.td.tsi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;

import br.edu.utfpr.td.tsi.biblioteca.etl.Job;
import br.edu.utfpr.td.tsi.model.Orientacao;

@SpringBootApplication
@ImportResource({ "file:./applicationContext.xml" })
public class Main {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);
        
        System.out.println("Iniciando tratamento de dados...");
        
        ExtratorJson extrator = new ExtratorJson();
        // ExtratorMongo extrator = context.getBean(ExtratorMongo.class);
        TransformadorJson transformador = new TransformadorJson();
        // TransformadorMongo transformador = context.getBean(TransformadorMongo.class);
        // CarregadorJson carregador = context.getBean(CarregadorJson.class);
        CarregadorMongo carregador = context.getBean(CarregadorMongo.class);
        
        Job<Orientacao, Orientacao> job = new Job<>();
        job.setExtrator(extrator);
        job.setTransformador(transformador);
        job.setCarregador(carregador);
        job.executar();
    }
}
