# JVM, class loading, memória e JFR

Observa a JVM com classes carregadas, MXBeans e Java Flight Recorder. O class loader carrega classes e a JVM resolve suas dependências. Instâncias normalmente vivem no heap. Cada thread tem suas próprias pilhas de execução. A JVM decide quando recolher objetos inalcançáveis.

## Para que serve

Conhecer class loaders e memória da JVM ajuda a investigar classes não encontradas, pressão no heap e pausas de coleta. Use JFR para gravar o que ocorreu durante um período de lentidão e correlacionar eventos da JVM com operações da aplicação.

## Exemplos

O exemplo consulta o class loader, a memória de heap e os coletores habilitados.

**Atenção.** Memória usada e momento do garbage collection variam. Um teste não deve exigir números exatos ou que System.gc colete algo.

- [Código dos exemplos](DiagnosticoJvm.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/jvm/execucao/DiagnosticoJvmTest.java)

```bash
./mvnw -Dtest=DiagnosticoJvmTest test
```

## Exercício

Grave um evento didático com JFR e leia seu conteúdo de volta.

Resultado esperado. A gravação contém um evento com a mensagem revisão.

[Solução em `gravarEvento`](DiagnosticoJvm.java#L40) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/jvm/execucao/DiagnosticoJvmTest.java#L26)
