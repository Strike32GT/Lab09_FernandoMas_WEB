package com.example.lab09_tarea_fernandomas.services;

import com.example.lab09_tarea_fernandomas.model.Habitacion;

import java.util.List;

public interface HabitacionService {

    Habitacion registrar(Habitacion habitacion);
    Habitacion actualizar(Habitacion habitacion);
    void eliminar(Integer id);
    Habitacion obtenerPorId(Integer id);
    List<Habitacion> listar();

}
