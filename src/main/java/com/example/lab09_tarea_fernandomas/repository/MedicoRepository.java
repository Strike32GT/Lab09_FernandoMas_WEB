package com.example.lab09_tarea_fernandomas.repository;

import com.example.lab09_tarea_fernandomas.model.Medico;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MedicoRepository extends MongoRepository<Medico,Integer> {
}
