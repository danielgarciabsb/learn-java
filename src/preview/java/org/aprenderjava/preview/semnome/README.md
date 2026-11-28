# Padrões e variáveis sem nome (Java 21 preview)

Descarta dados com o identificador reservado sublinhado. Num record pattern, o sublinhado aceita o componente sem atribuir um nome a ele. Numa variável local sem nome, o valor é inicializado, mas não pode ser lido.

Recurso experimental do JDK 21 (JEP 443). Ative o perfil Maven preview.

## Exemplos

O padrão de Aula preserva o tema e ignora a duração.

**Atenção.** Use um nome normal quando o valor participar do cálculo.

- [Código dos exemplos](PadroesSemNome.java)
- [Testes do capítulo](../../../../../../../src/preview/test/java/org/aprenderjava/preview/semnome/PadroesSemNomeTest.java)

```bash
./mvnw -Ppreview -Dtest=PadroesSemNomeTest test
```

## Exercício

Conte iterações sem usar a variável de elemento.

Resultado esperado. A entrada de três elementos retorna 3.

[Solução em `contar`](PadroesSemNome.java#L29) · [Teste do exercício](../../../../../../../src/preview/test/java/org/aprenderjava/preview/semnome/PadroesSemNomeTest.java#L21)
