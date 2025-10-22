package com.example.lab09_tarea_fernandomas.services.impl;

import com.example.lab09_tarea_fernandomas.model.Habitacion;
import com.example.lab09_tarea_fernandomas.repository.HabitacionRepository;
import com.example.lab09_tarea_fernandomas.services.HabitacionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitacionServiceImpl implements HabitacionService {

    private final HabitacionRepository habitacionRepository;

    public HabitacionServiceImpl(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    @Override
    public Habitacion registrar(Habitacion habitacion) {
        if (habitacion.getId()==null){
            habitacion.setId(generarNuevoId());
        }
        return habitacionRepository.save(habitacion);
    }

    @Override
    public Habitacion actualizar(Habitacion habitacion) {
        return habitacionRepository.save(habitacion);
    }

    @Override
    public void eliminar(Integer id) {
        habitacionRepository.deleteById(id);
    }

    @Override
    public Habitacion obtenerPorId(Integer id) {
        return habitacionRepository.findById(id).orElse(null);
    }

    @Override
    public List<Habitacion> listar() {
        return habitacionRepository.findAll();
    }

    private Integer generarNuevoId(){
        List<Habitacion> todos=habitacionRepository.findAll();

        if(todos.isEmpty()){
            return 1;
        }

        List<Integer> ids=todos.stream()
                .map(Habitacion::getId)
                .sorted()
                .toList();

        for(int i=1;i<=ids.size();i++){
            if (!ids.contains(i)){
                return i;
            }
        }

        return ids.get(ids.size()-1)+1;

    }

}
