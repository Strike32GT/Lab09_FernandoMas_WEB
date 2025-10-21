package com.example.lab09_tarea_fernandomas.services.impl;

import com.example.lab09_tarea_fernandomas.model.Medico;
import com.example.lab09_tarea_fernandomas.repository.MedicoRepository;
import com.example.lab09_tarea_fernandomas.services.MedicoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoServiceImpl implements MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoServiceImpl(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }


    @Override
    public Medico registrar(Medico medico) {
        return medicoRepository.save(medico);
    }

    @Override
    public Medico actualizar(Medico medico) {
        return medicoRepository.save(medico);
    }

    @Override
    public void eliminar(Integer id) {
        medicoRepository.deleteById(id);
    }

    @Override
    public Medico obtenerPorId(Integer id) {
        return medicoRepository.findById(id).orElse(null);
    }

    @Override
    public List<Medico> listar() {
        return medicoRepository.findAll();
    }
}
