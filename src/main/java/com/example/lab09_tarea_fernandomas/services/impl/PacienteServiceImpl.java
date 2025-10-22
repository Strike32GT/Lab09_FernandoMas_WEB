package com.example.lab09_tarea_fernandomas.services.impl;

import com.example.lab09_tarea_fernandomas.model.Paciente;
import com.example.lab09_tarea_fernandomas.repository.PacienteRepository;
import com.example.lab09_tarea_fernandomas.services.PacienteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteServiceImpl(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }


    @Override
    public Paciente registrar(Paciente paciente) {
        if (paciente.getId()==null){
            paciente.setId(generarNuevoId());
        }
        return pacienteRepository.save(paciente);
    }

    @Override
    public Paciente actualizar(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    @Override
    public void eliminar(Integer id) {
        pacienteRepository.deleteById(id);
    }

    @Override
    public Paciente obtenerPorId(Integer id) {
        return pacienteRepository.findById(id).orElse(null);
    }

    @Override
    public List<Paciente> listar() {
        return pacienteRepository.findAll();
    }

    private Integer generarNuevoId(){
        List<Paciente> todos=pacienteRepository.findAll();

        if(todos.isEmpty()){
            return 1;
        }

        List<Integer> ids=todos.stream()
                .map(Paciente::getId)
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
