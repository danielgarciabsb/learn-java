# Simple Factory

Centraliza a seleção de um produto em uma operação. A função criar escolhe o formatador pelo formato solicitado. O cliente chama a mesma fábrica para qualquer variante.

Este padrão é apresentado como complemento ao catálogo GoF.

## Para que serve

Use Simple Factory para centralizar a seleção de um produto a partir de um parâmetro, como a extensão de um arquivo. O chamador pede um importador para `csv` ou `json`, e a fábrica escolhe a implementação e trata os formatos desconhecidos.

## Como funciona

Uma função ou classe de fábrica recebe um seletor, escolhe uma implementação e devolve o produto por um contrato comum. No capítulo, o `switch` leva cada rótulo ao formatador correspondente e define a exceção para um formato desconhecido. Novas opções são acrescentadas a essa seleção central.

## Exemplos

O formato simples produz Java, e o formato colchetes produz [Java].

**Atenção.** Um tipo desconhecido deve ser tratado explicitamente, e adicionar formatos altera a seleção central.

- [Código dos exemplos](SimpleFactory.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/complementares/simplefactory/SimpleFactoryTest.java)

```bash
./mvnw -Dtest=SimpleFactoryTest test
```

## Exercício

Inclua o formato de título que prefixa Tema: ao texto.

Resultado esperado. A entrada Java resulta em Tema: Java.

[Solução em `formatarTitulo`](SimpleFactory.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/complementares/simplefactory/SimpleFactoryTest.java#L21)
