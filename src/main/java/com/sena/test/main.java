package com.sena.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class main {

	public static void main(String[] args) {
		SpringApplication.run(main.class, args);

		// Esto aparecerá en la consola al final del arranque
		System.out.println("\n========================================");
		System.out.println("☕ SISTEMA CAFETÍN SENA ARRANCADO");
		System.out.println("🚀 Módulos cargados: Security, Inventory, Ordering, Registration");
		System.out.println("========================================");
	}

}