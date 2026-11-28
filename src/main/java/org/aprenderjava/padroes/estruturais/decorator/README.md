# Decorator

Acrescenta comportamento envolvendo um objeto com o mesmo contrato. Prefixo e Colchetes implementam Texto e delegam à origem antes de modificar o resultado. Podem envolver outro decorador.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Exemplos

O texto Java recebe o prefixo Tema: e produz Tema: Java.

**Atenção.** A ordem de composição muda o resultado e deve ficar clara ao montar a cadeia.

- [Código dos exemplos](Decorator.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/decorator/DecoratorTest.java)

```bash
./mvnw -Dtest=DecoratorTest test
```

## Exercício

Envolva o prefixo com o decorador de colchetes.

Resultado esperado. O resultado é [Tema: Java].

[Solução em `combinarDecoradores`](Decorator.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/decorator/DecoratorTest.java#L19)
