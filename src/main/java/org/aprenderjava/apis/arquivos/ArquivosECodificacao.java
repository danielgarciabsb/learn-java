package org.aprenderjava.apis.arquivos;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

/** Escreve e lê texto com Path, Files, buffers e charset explícito. */
public final class ArquivosECodificacao {

    private ArquivosECodificacao() {
    }

    /**
     * Escreve texto e lê de volta com UTF-8 explícito.
     *
     * @param arquivo destino local
     * @param texto conteúdo de origem
     * @return texto lido
     * @throws IOException se ocorrer falha de I/O
     */
    public static String gravarELer(Path arquivo, String texto) throws IOException {
        Files.writeString(arquivo, texto, StandardCharsets.UTF_8);
        return Files.readString(arquivo, StandardCharsets.UTF_8);
    }

    /**
     * Cria uma vista de dois bytes sem mover a posição da origem.
     *
     * @return os dois bytes no recorte
     */
    public static byte[] recortarBuffer() {
        ByteBuffer origem = ByteBuffer.wrap(new byte[] {1, 2, 3, 4});
        ByteBuffer recorte = origem.slice(1, 2).asReadOnlyBuffer();
        byte[] bytes = new byte[recorte.remaining()];
        recorte.get(bytes);
        return bytes;
    }

    /**
     * Obtém o charset padrão configurado no processo.
     *
     * @return charset padrão do processo
     */
    public static Charset codificacaoPadrao() {
        return Charset.defaultCharset();
    }

    /**
     * Lê até encontrar uma linha com conteúdo.
     *
     * @param arquivo caminho do arquivo UTF-8
     * @return primeira linha não vazia, se houver
     * @throws IOException se ocorrer falha de leitura
     */
    public static Optional<String> primeiraLinhaUtil(Path arquivo) throws IOException {
        try (var leitor = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = leitor.readLine()) != null) {
                if (!linha.isBlank()) {
                    return Optional.of(linha);
                }
            }
        }
        return Optional.empty();
    }
}
