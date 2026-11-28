# Padrões e variáveis sem nome (Java 21 preview)

Descarta dados com o identificador reservado sublinhado. Num record pattern, o sublinhado aceita o componente sem atribuir um nome a ele. Numa variável local sem nome, o valor é inicializado, mas não pode ser lido.

Recurso experimental do JDK 21 (JEP 443). Ative o perfil Maven preview.

## Para que serve

Use `_` quando uma estrutura contém dados que precisam ser reconhecidos como parte de um padrão, mas que a operação atual dispensa. Para mostrar apenas o título de um item, o padrão pode extrair o título e descartar os outros componentes. Isso deixa visível quais dados o código usa.

## Como funciona

Em um padrão de record, `_` permite aceitar o valor de um componente sem criar uma variável que possa ser lida. O padrão externo ainda precisa corresponder ao tipo do record. Em um `for` aprimorado, `_` ocupa a posição da variável de cada elemento e o corpo continua executando normalmente para cada item.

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
