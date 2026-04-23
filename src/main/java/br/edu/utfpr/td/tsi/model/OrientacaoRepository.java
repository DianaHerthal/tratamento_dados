package br.edu.utfpr.td.tsi.model;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrientacaoRepository extends MongoRepository<Orientacao, String> {
    @Override
    List<Orientacao> findAll();     
    Optional<Orientacao> findByid(String id);
}
