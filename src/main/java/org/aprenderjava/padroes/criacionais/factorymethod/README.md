# Factory Method

Delega a criação de um produto a subclasses de um criador. Notificador contém o fluxo comum e chama criarCanal. Cada notificador concreto escolhe seu Canal sobrescrevendo o método de fábrica.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Factory Method quando uma classe define um fluxo comum e suas subclasses escolhem o objeto usado em uma etapa. Um exportador pode sempre ler dados, gravar e registrar o resultado, enquanto as subclasses fornecem um escritor de CSV ou de JSON.

## Como funciona

A classe base executa o fluxo comum e chama um método de criação sobrescrito pelas subclasses. O fluxo usa o produto pelo contrato declarado, enquanto a implementação concreta do criador decide que objeto entregar. No exemplo, `notificar()` usa o canal produzido por `criarCanal()` e aplica o mesmo formato de confirmação.

## Exemplos

O notificador de e-mail envia a mensagem e o criador registra o resultado.

**Atenção.** Uma seleção centralizada de tipos num switch é Simple Factory. Aqui a decisão fica com o criador concreto.

- [Código dos exemplos](FactoryMethod.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/criacionais/factorymethod/FactoryMethodTest.java)

```bash
./mvnw -Dtest=FactoryMethodTest test
```

## Exercício

Acrescente um notificador SMS usando a mesma operação notificar.

Resultado esperado. A confirmação começa com enviado: SMS.

[Solução em `notificarPorSms`](FactoryMethod.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/criacionais/factorymethod/FactoryMethodTest.java#L19)
