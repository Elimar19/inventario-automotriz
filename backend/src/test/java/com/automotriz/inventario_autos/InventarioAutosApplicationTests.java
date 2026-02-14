package com.automotriz.inventario_autos;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class InventarioAutosApplicationTest {

    @Test
    void contextLoads() {
        // Verifica que el contexto de Spring se carga
        assertTrue(true);
    }
    
    @Test
    void applicationStarts() {
        // Test simple
        InventarioAutosApplication.main(new String[]{});
        assertTrue(true);
    }
}