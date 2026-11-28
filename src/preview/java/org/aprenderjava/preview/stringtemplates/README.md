# String Templates (Java 21 preview)

Interpola expressões com STR. Uma expressão dentro de barra invertida e chaves fornece o valor que STR insere na string.

Recurso experimental do JDK 21 (JEP 430). Ative o perfil Maven preview.

## Para que serve

String Templates foram uma experiência para compor texto legível com valores calculados no próprio template. Um exemplo de uso seria montar uma mensagem de diagnóstico com o identificador e o tempo de execução de uma tarefa. No perfil Java 21, é possível praticar sintaxe e ver como o processador recebe o texto e os valores dinâmicos.

## Como funciona

O template é composto de fragmentos de texto e expressões. O Java avalia as expressões e disponibiliza ao processador os fragmentos e os respectivos valores. `STR` intercala o texto e a representação dos valores em uma `String`. Esse processamento produz texto bruto, que ainda pode exigir codificação conforme o formato de destino.

## Exemplos

Java e 21 produzem Tema: Java (21).

**Atenção.** STR não escapa valores para HTML, SQL ou outros formatos.

- [Código dos exemplos](InterpolacaoPreview.java)
- [Testes do capítulo](../../../../../../../src/preview/test/java/org/aprenderjava/preview/stringtemplates/InterpolacaoPreviewTest.java)

```bash
./mvnw -Ppreview -Dtest=InterpolacaoPreviewTest test
```

## Exercício

Calcule a versão dentro do template.

Resultado esperado. 8 + 13 produz Java 21.

[Solução em `calcularVersao`](InterpolacaoPreview.java#L25) · [Teste do exercício](../../../../../../../src/preview/test/java/org/aprenderjava/preview/stringtemplates/InterpolacaoPreviewTest.java#L19)
