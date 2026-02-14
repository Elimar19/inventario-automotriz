package com.automotriz.inventario_autos.controller;

import com.automotriz.inventario_autos.entity.Agencia;
import com.automotriz.inventario_autos.service.AgenciaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/agencias")

@Tag(name = "Agencias", description = "Operaciones CRUD para agencias")
public class AgenciaController {

    private final AgenciaService agenciaService;

    public AgenciaController(AgenciaService agenciaService) {
        this.agenciaService = agenciaService;
    }

    @GetMapping
    @Operation(summary = "Listar todas las agencias")
    public List<Agencia> listar() {
        return agenciaService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener agencia por ID")
    public ResponseEntity<Agencia> obtenerPorId(@PathVariable Long id) {
        try {
            Agencia agencia = agenciaService.obtener(id);
            return ResponseEntity.ok(agencia);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Operation(summary = "Crear nueva agencia")
    public ResponseEntity<Agencia> crear(@Valid @RequestBody Agencia agencia) {
        Agencia nueva = agenciaService.guardar(agencia);
        return ResponseEntity.ok(nueva);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar agencia")
    public ResponseEntity<Agencia> actualizar(@PathVariable Long id, @Valid @RequestBody Agencia agenciaDetalles) {
        try {
            Agencia actualizada = agenciaService.actualizar(id, agenciaDetalles);
            return ResponseEntity.ok(actualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar agencia")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            agenciaService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}