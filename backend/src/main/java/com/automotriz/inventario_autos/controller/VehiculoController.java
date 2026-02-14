package com.automotriz.inventario_autos.controller;

import com.automotriz.inventario_autos.entity.Vehiculo;
import com.automotriz.inventario_autos.service.VehiculoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/vehiculos")
@CrossOrigin(origins = "*") // Eliminado: ahora se usa CORS global
@Tag(name = "Vehículos", description = "Operaciones CRUD para vehículos")
public class VehiculoController {

    private final VehiculoService service;

    public VehiculoController(VehiculoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar todos los vehículos", description = "Obtiene una lista completa de todos los vehículos en el inventario")
    public List<Vehiculo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener vehículo por ID", description = "Obtiene un vehículo específico usando su ID")
    public ResponseEntity<Vehiculo> obtener(@PathVariable Long id) {
        try {
            Vehiculo vehiculo = service.obtener(id);
            return ResponseEntity.ok(vehiculo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Operation(summary = "Crear nuevo vehículo", description = "Crea un nuevo vehículo en el inventario")
    public ResponseEntity<Vehiculo> crear(@Valid @RequestBody Vehiculo vehiculo) {
        Vehiculo nuevo = service.guardar(vehiculo);
        return ResponseEntity.ok(nuevo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar vehículo", description = "Actualiza todos los campos de un vehículo existente")
    public ResponseEntity<Vehiculo> actualizar(@PathVariable Long id, @Valid @RequestBody Vehiculo vehiculoDetalles) {
        try {
            Vehiculo actualizado = service.actualizar(id, vehiculoDetalles);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar vehículo", description = "Elimina un vehículo del inventario por su ID")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/foto")
    @Operation(summary = "Subir foto del vehículo", description = "Sube una imagen para un vehículo específico")
    public ResponseEntity<?> subirFoto(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) return ResponseEntity.badRequest().body("El archivo está vacío");
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return ResponseEntity.badRequest().body("Solo se permiten archivos de imagen");
            }

            // Usar carpeta relativa "uploads" compatible con Docker y WebConfig
            Path uploadPath = Paths.get("uploads");
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

            String originalFileName = file.getOriginalFilename();
            String fileExtension = "";
            if (originalFileName != null && originalFileName.contains(".")) {
                fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
            }

            String newFileName = id + "_" + System.currentTimeMillis() + fileExtension;
            Path filePath = uploadPath.resolve(newFileName);

            Files.copy(file.getInputStream(), filePath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

            Vehiculo vehiculo = service.obtener(id);
            String imageUrl = "/uploads/" + newFileName; // URL relativa
            vehiculo.setImagenUrl(imageUrl);
            service.guardar(vehiculo);

            return ResponseEntity.ok(java.util.Map.of("imagenUrl", imageUrl));

        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Vehículo no encontrado con ID: " + id);
        } catch (IOException e) {
            return ResponseEntity.status(500).body("Error al guardar la imagen: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error inesperado: " + e.getMessage());
        }
    }

    @GetMapping("/{id}/foto")
    @Operation(summary = "Obtener foto del vehículo", description = "Obtiene la URL de la imagen de un vehículo")
    public ResponseEntity<?> obtenerFoto(@PathVariable Long id) {
        try {
            Vehiculo vehiculo = service.obtener(id);
            if (vehiculo.getImagenUrl() == null || vehiculo.getImagenUrl().isEmpty()) {
                return ResponseEntity.status(404).body("El vehículo no tiene imagen asociada");
            }
            return ResponseEntity.ok(java.util.Map.of("imagenUrl", vehiculo.getImagenUrl()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Vehículo no encontrado con ID: " + id);
        }
    }

    @DeleteMapping("/{id}/foto")
    @Operation(summary = "Eliminar foto del vehículo")
    public ResponseEntity<?> eliminarFoto(@PathVariable Long id) {
        try {
            Vehiculo vehiculo = service.obtener(id);
            if (vehiculo.getImagenUrl() != null) {
                Path path = Paths.get(vehiculo.getImagenUrl().replace("/uploads/", "uploads/"));
                Files.deleteIfExists(path);
                vehiculo.setImagenUrl(null);
                service.guardar(vehiculo);
            }
            return ResponseEntity.ok("Imagen eliminada");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error eliminando imagen: " + e.getMessage());
        }
    }
}