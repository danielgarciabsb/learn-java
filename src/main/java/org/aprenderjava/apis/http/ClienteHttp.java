package org.aprenderjava.apis.http;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;

/** Envia requisições síncronas e assíncronas com HttpClient. */
public final class ClienteHttp {

    private ClienteHttp() {
    }

    /**
     * Envia GET e mantém status e corpo para o chamador.
     *
     * @param cliente cliente HTTP a reutilizar
     * @param endereco endereço a consultar
     * @return resposta com status e corpo
     * @throws IOException se a comunicação falhar
     * @throws InterruptedException se a espera for interrompida
     */
    public static HttpResponse<String> consultar(HttpClient cliente, URI endereco) throws IOException, InterruptedException {
        return cliente.send(requisicao(endereco), HttpResponse.BodyHandlers.ofString());
    }

    /**
     * Devolve o corpo futuro somente para respostas de status 200.
     *
     * @param cliente cliente HTTP a reutilizar
     * @param endereco endereço a consultar
     * @return corpo futuro ou falha se o status não for 200
     */
    public static CompletableFuture<String> lerComSucesso(HttpClient cliente, URI endereco) {
        return cliente.sendAsync(requisicao(endereco), HttpResponse.BodyHandlers.ofString())
                .thenApply(resposta -> {
                    if (resposta.statusCode() != 200) {
                        throw new IllegalStateException("HTTP " + resposta.statusCode());
                    }
                    return resposta.body();
                });
    }

    /** Aplica o mesmo prazo a todas as operações deste capítulo. */
    private static HttpRequest requisicao(URI endereco) {
        return HttpRequest.newBuilder(endereco).timeout(Duration.ofSeconds(3)).GET().build();
    }
}
