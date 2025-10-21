package com.example.lab09_tarea_fernandomas.repository;

import com.example.lab09_tarea_fernandomas.model.Habitacion;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface HabitacionRepository extends MongoRepository<Habitacion,Integer> {
}
