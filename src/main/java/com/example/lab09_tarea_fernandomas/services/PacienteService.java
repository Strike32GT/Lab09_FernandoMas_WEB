package com.example.lab09_tarea_fernandomas.services;

import com.example.lab09_tarea_fernandomas.model.Paciente;

import java.util.List;

public interface PacienteService {
    Paciente registrar(Paciente paciente);
    Paciente actualizar(Paciente paciente);
    void eliminar(Integer id);
    Paciente obtenerPorId(Integer id);
    List<Paciente> listar();
}
