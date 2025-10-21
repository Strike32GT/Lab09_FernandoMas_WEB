package com.example.lab09_tarea_fernandomas.repository;

import com.example.lab09_tarea_fernandomas.model.Paciente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PacienteRepository extends MongoRepository<Paciente,Integer> {
}
