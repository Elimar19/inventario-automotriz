package com.automotriz.inventario_autos.service;

import com.automotriz.inventario_autos.entity.Agencia;
import com.automotriz.inventario_autos.repository.AgenciaRepository;
import com.automotriz.inventario_autos.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AgenciaService {

    private final AgenciaRepository agenciaRepo;

    public AgenciaService(AgenciaRepository agenciaRepo) {
        this.agenciaRepo = agenciaRepo;
    }

    public List<Agencia> listar() {
        return agenciaRepo.findAll();
    }

    public Agencia guardar(Agencia agencia) {
        return agenciaRepo.save(agencia);
    }

    public Agencia obtener(Long id) {
        return agenciaRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agencia con ID " + id + " no encontrada"));
    }

    public void eliminar(Long id) {
        if (!agenciaRepo.existsById(id)) {
            throw new ResourceNotFoundException("Agencia con ID " + id + " no encontrada");
        }
        agenciaRepo.deleteById(id);
    }

    // ✅ MÉTODO ACTUALIZACIÓN COMPLETA
    @Transactional
    public Agencia actualizar(Long id, Agencia agenciaDetalles) {
        Agencia existente = obtener(id);

        // Copiar todos los campos
        existente.setNombre(agenciaDetalles.getNombre());
        existente.setUbicacion(agenciaDetalles.getUbicacion());
        existente.setMediosPago(agenciaDetalles.getMediosPago());

        return guardar(existente);
    }
}