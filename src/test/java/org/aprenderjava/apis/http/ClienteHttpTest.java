package org.aprenderjava.apis.http;

import org.junit.jupiter.api.Test;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutionException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.apis.http.ClienteHttp.*;

/** Verifica os resultados do capítulo de Cliente HTTP do JDK. */
class ClienteHttpTest {

    private static final java.util.concurrent.TimeUnit SECONDS = java.util.concurrent.TimeUnit.SECONDS;
    private HttpServer servidor;
    private URI base;

    /** Abre uma porta dinâmica no loopback para a fixture local do capítulo. */
    @BeforeEach
    void iniciarServidor() throws Exception {
        servidor = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        servidor.createContext("/curso", troca -> {
            try (troca) {
                byte[] corpo = "Java".getBytes(StandardCharsets.UTF_8);
                troca.sendResponseHeaders(200, corpo.length);
                troca.getResponseBody().write(corpo);
            }
        });
        servidor.start();
        base = URI.create("http://127.0.0.1:" + servidor.getAddress().getPort());
    }

    /** Fecha o servidor mesmo quando uma asserção falha. */
    @AfterEach
    void pararServidor() {
        if (servidor != null) {
            servidor.stop(0);
        }
    }

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        try (var cliente = HttpClient.newHttpClient()) {
            var resposta = consultar(cliente, base.resolve("/curso"));
            assertEquals(200, resposta.statusCode());
            assertEquals("Java", resposta.body());
            assertEquals(404, consultar(cliente, base.resolve("/ausente")).statusCode());
        }
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        try (var cliente = HttpClient.newHttpClient()) {
            assertEquals("Java", lerComSucesso(cliente, base.resolve("/curso")).get(5, SECONDS));
            var erro = assertThrows(ExecutionException.class,
                    () -> lerComSucesso(cliente, base.resolve("/ausente")).get(5, SECONDS));
            assertEquals("HTTP 404", erro.getCause().getMessage());
        }
    }
}
