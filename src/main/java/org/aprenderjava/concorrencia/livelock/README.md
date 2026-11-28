# Livelock

Livelock ocorre quando as tarefas seguem reagindo umas às outras e alterando seu estado, mas as operações que deveriam concluir permanecem sem progresso. O sinal característico é a repetição de ações como adquirir, desistir e tentar de novo. [Java Tutorials sobre starvation e livelock](https://docs.oracle.com/javase/tutorial/essential/concurrency/starvelive.html)

## Para que serve

Estude livelock para diagnosticar sistemas com muitas tentativas e poucas conclusões. Por exemplo, duas transferências precisam travar as mesmas contas. Cada uma segura uma conta, tenta adquirir a outra e, ao encontrar o lock ocupado, solta o seu. Se as duas repetirem esse comportamento juntas, as transferências continuam pendentes.

## Como funciona

Em cada rodada do exemplo, uma thread segura A e a outra segura B. A primeira espera na barreira até que a segunda também tenha seu primeiro lock. Depois, ambas chamam `tryLock()` para tentar adquirir o outro lock. Uma segunda passagem pela barreira mantém os locks ocupados até que ambas tenham tentado. As duas liberam seus locks e o mesmo padrão se repete.

Uma ordem comum de aquisição remove a simetria. Uma operação obtém A e pode avançar até B, enquanto a outra aguarda A. Quando a operação permite novas tentativas, limitar a quantidade de retries e combinar intervalos crescentes (*backoff*) com atraso aleatório (*jitter*) ajuda a evitar que as tarefas voltem a competir no mesmo instante.

## Exemplos

As duas threads fazem três rodadas de tentativas e concluem zero operações. A barreira controla o interleaving e o limite de rodadas encerra a demonstração.

- [Código do exemplo](Livelock.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/livelock/LivelockTest.java)

```bash
./mvnw -Dtest=LivelockTest test
```

## Exercício

Faça as duas operações adquirirem os locks em uma ordem global, A antes de B.

Resultado esperado. As duas operações concluem.

[Solução em `executarEmOrdem`](../deadlock/Deadlock.java#L59) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/livelock/LivelockTest.java#L19)
