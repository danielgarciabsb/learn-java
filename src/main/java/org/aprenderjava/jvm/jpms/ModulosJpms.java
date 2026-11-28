package org.aprenderjava.jvm.jpms;

import java.lang.module.Configuration;
import java.lang.module.ModuleFinder;
import java.nio.file.Path;
import java.util.Set;

/** Resolve e carrega dois módulos nomeados numa camada própria. */
public final class ModulosJpms {

    private ModulosJpms() {
    }

    /**
     * Resolve o consumidor e suas dependências em uma camada nova.
     *
     * @param modulos pasta de módulos compilados
     * @return camada que contém consumidor e biblioteca
     */
    public static ModuleLayer carregar(Path modulos) {
        ModuleLayer pai = ModuleLayer.boot();
        ModuleFinder finder = ModuleFinder.of(modulos);
        Configuration configuracao = pai.configuration().resolve(finder, ModuleFinder.of(),
                Set.of("aprendizado.consumidor"));
        return pai.defineModulesWithOneLoader(configuracao, ClassLoader.getSystemClassLoader());
    }

    /**
     * Invoca a API exportada pelo consumidor, carregada pela camada.
     *
     * @param camada camada que define o consumidor
     * @return texto produzido pelo consumidor
     * @throws ReflectiveOperationException se a API do consumidor não estiver disponível
     */
    public static String executar(ModuleLayer camada) throws ReflectiveOperationException {
        ClassLoader loader = camada.findLoader("aprendizado.consumidor");
        Class<?> classe = loader.loadClass("curso.consumidor.Catalogo");
        return (String) classe.getMethod("tema").invoke(null);
    }

    /**
     * Verifica se o pacote da biblioteca está exportado ao consumidor.
     *
     * @param camada camada que define os dois módulos
     * @param pacote nome do pacote consultado
     * @return se o consumidor lê a biblioteca e pode acessar o pacote
     */
    public static boolean exportadoAoConsumidor(ModuleLayer camada, String pacote) {
        Module biblioteca = camada.findModule("aprendizado.biblioteca").orElseThrow();
        Module consumidor = camada.findModule("aprendizado.consumidor").orElseThrow();
        return consumidor.canRead(biblioteca) && biblioteca.isExported(pacote, consumidor);
    }
}
