package com.example.Projeto_Spring.model;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CLienteRepository extends CrudRepository<Cliente, Long> {
}
