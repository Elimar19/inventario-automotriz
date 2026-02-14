package com.automotriz.inventario_autos.service;

import com.automotriz.inventario_autos.entity.Agencia;
import com.automotriz.inventario_autos.entity.Vehiculo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;


import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@TestPropertySource(locations = "classpath:application-test.properties")
class VehiculoServiceIntegrationTest {

    @Autowired
    private VehiculoService vehiculoService;

    @Autowired
    private AgenciaService agenciaService;

    @Test
    void guardarYRecuperarVehiculo() {

        // Crear agencia primero (relación obligatoria)
        Agencia agencia = new Agencia();
        agencia.setNombre("Agencia Test");
        agencia.setUbicacion("Madrid");
        agencia.setMediosPago("Tarjeta");
        Agencia agenciaGuardada = agenciaService.guardar(agencia);

        // Crear vehículo
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setTitulo("Toyota Corolla");
        vehiculo.setDescripcion("Vehículo de prueba");
        vehiculo.setMotor("2.0");
        vehiculo.setCilindrada("2000cc");
        vehiculo.setAnio(2024);
        vehiculo.setPrecioVentaUSD(15000.0);
        vehiculo.setPrecioVentaVES(600000.0);
        vehiculo.setPrecioAlquilerUSD(50.0);
        vehiculo.setPrecioAlquilerVES(2000.0);

        // Guardar vehículo
        Vehiculo guardado = vehiculoService.guardar(vehiculo);

        assertNotNull(guardado.getId(), "Debe guardarse con ID");

        // Recuperar vehículo
        Vehiculo recuperado = vehiculoService.obtener(guardado.getId());

        assertNotNull(recuperado);
        assertEquals("Toyota Corolla", recuperado.getTitulo());
        assertEquals(agenciaGuardada.getId(), recuperado.getAgencia().getId());
    }

    @Test
    void listarVehiculos() {

        Agencia agencia = new Agencia();
        agencia.setNombre("Agencia Lista");
        agencia.setUbicacion("Barcelona");
        agencia.setMediosPago("Transferencia");
        Agencia agenciaGuardada = agenciaService.guardar(agencia);

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setTitulo("Mazda 3");
        vehiculo.setDescripcion("Test listado");
        vehiculo.setMotor("2.5");
        vehiculo.setCilindrada("2500cc");
        vehiculo.setAnio(2023);
        vehiculo.setPrecioVentaUSD(17000.0);
        vehiculo.setPrecioVentaVES(610000.0);
        vehiculo.setPrecioAlquilerUSD(40.0);
        vehiculo.setPrecioAlquilerVES(2100.0);
        vehiculo.setAgencia(agenciaGuardada);

        vehiculoService.guardar(vehiculo);

        var lista = vehiculoService.listar();

        assertNotNull(lista);
        assertFalse(lista.isEmpty());
    }
}
