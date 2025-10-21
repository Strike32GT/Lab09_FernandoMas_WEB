package com.example.lab09_tarea_fernandomas.services;

import com.example.lab09_tarea_fernandomas.model.Medico;

import java.util.List;

public interface MedicoService {
    Medico registrar(Medico medico);
    Medico actualizar(Medico medico);
    void eliminar(Integer id);
    Medico obtenerPorId(Integer id);
    List<Medico> listar();
}
