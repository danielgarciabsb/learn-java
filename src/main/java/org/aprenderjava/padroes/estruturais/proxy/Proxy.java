package org.aprenderjava.padroes.estruturais.proxy;

import java.util.concurrent.atomic.AtomicInteger;

/** Controla o acesso a um objeto mantendo a mesma interface. */
public final class Proxy {

    private Proxy() {
    }

    /**
     * Permite que o leitor acesse o documento.
     *
     * @return conteúdo do documento
     */
    public static String lerAutorizado() {
        return new DocumentoProtegido(usuario -> "Java").ler("leitor");
    }

    /**
     * Confere que o documento real fica intocado após a recusa.
     *
     * @return true se o proxy negar acesso sem ler o documento real
     */
    public static boolean impedirLeitura() {
        var leituras = new AtomicInteger();
        Documento real = usuario -> {
            leituras.incrementAndGet();
            return "Java";
        };
        try {
            new DocumentoProtegido(real).ler("visitante");
            return false;
        } catch (SecurityException erro) {
            return leituras.get() == 0;
        }
    }

    /** Contrato compartilhado entre o objeto real e seu representante. */
    interface Documento {
        String ler(String usuario);
    }

    /** Proxy de proteção para o exemplo local. */
    record DocumentoProtegido(Documento real) implements Documento {
        @Override
        public String ler(String usuario) {
            if (!"leitor".equals(usuario)) {
                throw new SecurityException("Usuário sem permissão");
            }
            return real.ler(usuario);
        }
    }
}
