package com.exemplo.funcionarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FuncionariosApplication {

    public static void main(String[] args) {
        SpringApplication.run(FuncionariosApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  Sistema de Funcionários iniciado!");
        System.out.println("  Acesse: http://localhost:8080");
        System.out.println("  Banco H2: http://localhost:8080/h2-console");
        System.out.println("========================================\n");
    }
}
