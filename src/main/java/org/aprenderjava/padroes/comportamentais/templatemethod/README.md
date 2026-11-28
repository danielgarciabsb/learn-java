# Template Method

Fixa a sequência de um algoritmo e permite personalizar etapas. Relatorio define gerar como final e delega título e formatação a métodos sobrescritos nas subclasses.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Template Method quando várias implementações seguem uma sequência fixa de passos e algumas etapas variam. Uma rotina de importação pode sempre ler, validar e gravar dados nessa ordem. As subclasses de CSV e JSON implementam apenas a leitura específica de cada formato.

## Como funciona

O método de template chama os passos em uma ordem definida na classe base. Declarar esse método `final` protege a sequência de sobrescritas. Passos abstratos exigem uma implementação e passos com implementação padrão podem ser reutilizados ou ajustados. O relatório do capítulo mantém a montagem e permite mudar a formatação.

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
