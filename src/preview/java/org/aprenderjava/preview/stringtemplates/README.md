# String Templates (Java 21 preview)

Interpola expressões com STR. Uma expressão dentro de barra invertida e chaves fornece o valor que STR insere na string.

Recurso experimental do JDK 21 (JEP 430). Ative o perfil Maven preview.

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
