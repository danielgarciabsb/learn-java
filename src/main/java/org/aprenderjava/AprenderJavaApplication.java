package org.aprenderjava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Inicia a aplicação Spring Boot com o catálogo MVC e os exemplos de persistência. */
@SpringBootApplication
public class AprenderJavaApplication {

    /** Construtor utilizado pelo Spring na configuração da aplicação. */
    public AprenderJavaApplication() {
    }

    /**
     * Inicializa o contexto Spring e o servidor web local.
     *
     * @param args argumentos de configuração do Spring Boot
     */
    public static void main(String[] args) {
        SpringApplication.run(AprenderJavaApplication.class, args);
    }
}
