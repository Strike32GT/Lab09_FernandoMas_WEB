package com.example.lab09_tarea_fernandomas.repository;

import com.example.lab09_tarea_fernandomas.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario,Integer>{
}
