# Text blocks

Representa strings multilinha com delimitadores de três aspas. A indentação incidental é removida pelo compilador. Onde as aspas de fechamento ficam determina a margem e se o texto termina em quebra de linha.

Text blocks e String.formatted tornaram-se disponíveis de forma definitiva no Java 15.

## Para que serve

Use text blocks para escrever conteúdo multilinha diretamente no código, como SQL estático, JSON de teste ou mensagens formatadas. A estrutura do texto fica visível no editor. Ao escrever SQL com valores vindos do usuário, passe esses valores por parâmetros na execução.

## Como funciona

O compilador remove a indentação incidental comum e normaliza as quebras de linha antes de interpretar as sequências de escape. O conteúdo resultante é uma `String`. No exemplo, os dois espaços que excedem a margem comum permanecem e a posição do delimitador final mantém a última quebra de linha.

## Exemplos

O bloco contém Java, depois uma linha com dois espaços seguida de JVM e uma quebra final.

**Atenção.** Text blocks continuam sendo String. Use formatted ou outro mecanismo quando houver parâmetros.

- [Código dos exemplos](BlocosDeTexto.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/modernos/textblocks/BlocosDeTextoTest.java)

```bash
./mvnw -Dtest=BlocosDeTextoTest test
```

## Exercício

Preencha um bloco multilinha com o nome de um tema.

Resultado esperado. O texto contém a linha Tema: Java, a linha Exercício e uma quebra final.

[Solução em `cartaz`](BlocosDeTexto.java#L27) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/modernos/textblocks/BlocosDeTextoTest.java#L19)
