# Template Method

Fixa a sequência de um algoritmo e permite personalizar etapas. Relatorio define gerar como final e delega título e formatação a métodos sobrescritos nas subclasses.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Exemplos

A saída de texto é Temas seguida de Java na linha seguinte.

**Atenção.** O método de template deve controlar a ordem. Defina quais etapas são obrigatórias e quais podem ter um padrão.

- [Código dos exemplos](TemplateMethod.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/templatemethod/TemplateMethodTest.java)

```bash
./mvnw -Dtest=TemplateMethodTest test
```

## Exercício

Implemente um relatório que envolva cada item com colchetes.

Resultado esperado. A segunda linha fica [Java], e a primeira continua Temas.

[Solução em `gerarComColchetes`](TemplateMethod.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/templatemethod/TemplateMethodTest.java#L19)
