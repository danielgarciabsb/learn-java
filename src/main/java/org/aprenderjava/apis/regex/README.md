# Expressões regulares

Compila padrões e usa grupos para extrair ou validar texto. Pattern pode ser reutilizado. Cada Matcher mantém a posição de busca e os grupos do último resultado.

## Para que serve

Use expressões regulares para reconhecer formatos de texto, como localizar códigos de pedido em um log ou verificar a estrutura de um número de protocolo. Grupos de captura permitem extrair somente a parte de interesse, como o ano embutido em um identificador.

## Como funciona

`Pattern` contém a expressão compilada. Cada `Matcher` mantém a posição de busca em uma entrada. `find()` avança para a próxima correspondência, enquanto `matches()` testa toda a região. O grupo zero contém o trecho completo encontrado, e os parênteses de captura numerados permitem ler partes específicas.

## Exemplos

A busca em JAVA-21 e JVM-17 retorna os identificadores 21 e 17.

**Atenção.** matches exige correspondência da entrada inteira. find pode localizar uma correspondência parcial.

- [Código dos exemplos](ExpressoesRegulares.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/apis/regex/ExpressoesRegularesTest.java)

```bash
./mvnw -Dtest=ExpressoesRegularesTest test
```

## Exercício

Valide um código que contém letras maiúsculas, hífen e dígitos.

Resultado esperado. JAVA-21 é válido; o mesmo código precedido de texto é inválido.

[Solução em `codigoValido`](ExpressoesRegulares.java#L36) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/apis/regex/ExpressoesRegularesTest.java#L22)
