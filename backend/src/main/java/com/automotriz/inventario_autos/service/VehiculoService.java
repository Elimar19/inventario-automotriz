package com.automotriz.inventario_autos.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import com.automotriz.inventario_autos.repository.VehiculoRepository;
import com.automotriz.inventario_autos.entity.Vehiculo;
import com.automotriz.inventario_autos.exception.ResourceNotFoundException;

@Service

public class VehiculoService {

    private final VehiculoRepository vehiculoRepo;

    public VehiculoService(VehiculoRepository vehiculoRepo) {
        this.vehiculoRepo = vehiculoRepo;
    }

    public List<Vehiculo> listar() {
        return vehiculoRepo.findAll();
    }

    public Vehiculo guardar(Vehiculo vehiculo) {
        return vehiculoRepo.save(vehiculo);
    }

    public Vehiculo obtener(Long id) {
        return vehiculoRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo con ID " + id + " no encontrado"));
    }

    public void eliminar(Long id) {
        if (!vehiculoRepo.existsById(id)) {
            throw new ResourceNotFoundException("Vehículo con ID " + id + " no encontrado");
        }
        vehiculoRepo.deleteById(id);
    }

    // Actualización parcial
    @Transactional
    public Vehiculo actualizar(Long id, Vehiculo vehiculoDetalles) {
        // 1. Verificar que existe
        Vehiculo existente = obtener(id);

        // 2. Copiar TODOS los campos del objeto recibido al existente
        existente.setModelo(vehiculoDetalles.getModelo());
        existente.setDescripcion(vehiculoDetalles.getDescripcion());
        existente.setAnio(vehiculoDetalles.getAnio());
        existente.setPrecioVentaUSD(vehiculoDetalles.getPrecioVentaUSD());
        existente.setPrecioVentaVES(vehiculoDetalles.getPrecioVentaVES());
        existente.setPrecioAlquilerUSD(vehiculoDetalles.getPrecioAlquilerUSD());
        existente.setPrecioAlquilerVES(vehiculoDetalles.getPrecioAlquilerVES());
        existente.setMotor(vehiculoDetalles.getMotor());
        existente.setCilindrada(vehiculoDetalles.getCilindrada());
        existente.setTitulo(vehiculoDetalles.getTitulo());

        // Actualizar imagen si se proporciona
        if (vehiculoDetalles.getImagenUrl() != null) {
            existente.setImagenUrl(vehiculoDetalles.getImagenUrl());
        }

        // 3. Manejar la agencia (importante: debe existir en BD)
        if (vehiculoDetalles.getAgencia() != null && vehiculoDetalles.getAgencia().getId() != null) {
            existente.setAgencia(vehiculoDetalles.getAgencia());
        }

        // 4. Guardar (JPA hará UPDATE porque el objeto está managed)
        return vehiculoRepo.save(existente);
    }
}
