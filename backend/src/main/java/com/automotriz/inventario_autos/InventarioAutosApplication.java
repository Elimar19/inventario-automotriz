package com.automotriz.inventario_autos;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.automotriz.inventario_autos.repository.AgenciaRepository;
import com.automotriz.inventario_autos.repository.VehiculoRepository;
import com.automotriz.inventario_autos.entity.Agencia;
import com.automotriz.inventario_autos.entity.Vehiculo;


import java.util.List;

@SpringBootApplication
public class InventarioAutosApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventarioAutosApplication.class, args);
	}

	@Bean
	CommandLineRunner initData(AgenciaRepository agenciaRepo, VehiculoRepository vehiculoRepo) {
		return args -> {
			// Verificar si ya hay datos
			if (agenciaRepo.count() == 0 && vehiculoRepo.count() == 0) {
			// Crear agencias
			Agencia a1 = new Agencia("Agencia Central", "Caracas", "Efectivo, Tarjeta");
			Agencia a2 = new Agencia("Agencia Norte", "Maracaibo", "Tarjeta, Transferencia");

			agenciaRepo.saveAll(List.of(a1, a2));

			// Crear vehículos
			Vehiculo v1 = new Vehiculo(
					"Toyota Corolla", 2020, "1.8L", "Sedan confiable",
					"Corolla", "Motor 1.8L", 50.0, 200.0, 12000.0, 48000.0, a1
			);

			Vehiculo v2 = new Vehiculo(
					"Ford Ranger", 2022, "2.2L", "Pickup robusta",
					"Ranger", "Motor 2.2L", 80.0, 320.0, 25000.0, 100000.0, a2
			);

			vehiculoRepo.saveAll(List.of(v1, v2));

			System.out.println("✅ Datos iniciales insertados correctamente.");
		} else {
            System.out.println("⚠️  Ya existen datos en la BD. No se insertaron nuevos.");
            System.out.println("📊 Agencias: " + agenciaRepo.count() + ", Vehículos: " + vehiculoRepo.count());
        }
		};
	}
}
