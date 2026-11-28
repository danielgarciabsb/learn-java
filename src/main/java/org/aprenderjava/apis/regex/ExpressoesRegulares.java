package org.aprenderjava.apis.regex;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/** Compila padrões e usa grupos para extrair ou validar texto. */
public final class ExpressoesRegulares {

    private ExpressoesRegulares() {
    }

    private static final Pattern CODIGO = Pattern.compile("([A-Z]+)-(\\d+)");

    /**
     * Encontra as ocorrências e extrai o grupo com os dígitos.
     *
     * @param texto texto a pesquisar
     * @return identificadores por ordem de ocorrência
     */
    public static List<String> extrairIds(String texto) {
        var matcher = CODIGO.matcher(texto);
        List<String> ids = new ArrayList<>();
        while (matcher.find()) {
            ids.add(matcher.group(2));
        }
        return ids;
    }

    /**
     * Verifica o padrão contra toda a entrada.
     *
     * @param codigo entrada a validar
     * @return se a entrada inteira segue o padrão
     */
    public static boolean codigoValido(String codigo) {
        return CODIGO.matcher(codigo).matches();
    }
}
