package com.automotriz.inventario_autos.service;

import com.automotriz.inventario_autos.entity.Agencia;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@TestPropertySource(locations = "classpath:application-test.properties")
class AgenciaServiceIntegrationTest {

    @Autowired
    private AgenciaService agenciaService;
    
    @Test
    void guardarYRecuperarAgencia() {
        // 1. Crear nueva agencia
        Agencia nuevaAgencia = new Agencia();
        nuevaAgencia.setNombre("Agencia Test");
        nuevaAgencia.setUbicacion("Madrid");
        nuevaAgencia.setMediosPago("Tarjeta, efectivo");

        
        // 2. Guardar
        Agencia agenciaGuardada = agenciaService.guardar(nuevaAgencia);
        
        // 3. Verificar que se guardó con ID
        assertNotNull(agenciaGuardada.getId(), "Debe tener ID después de guardar");
        
        // 4. Buscar por ID
        Agencia agenciaRecuperada = agenciaService.obtener(agenciaGuardada.getId());
        
        // 5. Verificar que es la misma
        assertNotNull(agenciaRecuperada);
        assertEquals(agenciaGuardada.getId(), agenciaRecuperada.getId());
        assertEquals("Agencia Test", agenciaRecuperada.getNombre());
    }
    
    @Test
    void listarTodasLasAgencias() {
        // Crear una agencia
        Agencia agencia = new Agencia();
        agencia.setNombre("Agencia Listado");
        agencia.setUbicacion("Barcelona");
        agencia.setMediosPago("Transferencia");
        
        agenciaService.guardar(agencia);
        
        // Obtener listado
        var agencias = agenciaService.listar();
        
        // Verificar
        assertNotNull(agencias);
        assertTrue(agencias.size() > 0);
    }
}