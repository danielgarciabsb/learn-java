# Simple Factory

Centraliza a seleção de um produto em uma operação. A função criar escolhe o formatador pelo formato solicitado. O cliente chama a mesma fábrica para qualquer variante.

Este padrão é apresentado como complemento ao catálogo GoF.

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
