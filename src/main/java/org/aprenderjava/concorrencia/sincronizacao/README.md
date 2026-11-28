# Condições de corrida, sincronização e visibilidade

Compara interleavings, monitores, atomics, volatile e atualização atômica de mapas. Um incremento envolve leitura, cálculo e escrita. Duas tarefas podem perder atualizações. synchronized usa o mesmo monitor para exclusão mútua e visibilidade. AtomicInteger concentra o incremento em uma operação atômica. volatile publica alterações da variável, mas não torna ++ atômico.

## Exemplos

Duas tarefas leem 0 antes de escrever e o contador inseguro termina em 1. As versões protegidas chegam a 2.

**Atenção.** Para uma operação composta sobre um mapa concorrente, prefira operações atômicas como merge ou compute a combinar get com put.

- [Código dos exemplos](EstadoCompartilhado.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/sincronizacao/EstadoCompartilhadoTest.java)

```bash
./mvnw -Dtest=EstadoCompartilhadoTest test
```

## Exercício

Conte duas ocorrências concorrentes da mesma chave usando ConcurrentHashMap.merge.

Resultado esperado. A contagem final para Java é 2.

[Solução em `contarNoMapa`](EstadoCompartilhado.java#L96) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/sincronizacao/EstadoCompartilhadoTest.java#L24)
