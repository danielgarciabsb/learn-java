# Inferência local com var

Deixa o compilador inferir o tipo estático a partir do inicializador. Var vale para variáveis locais com inicializador e pode ser usado em laços. O tipo inferido continua fixo e sujeito às mesmas verificações.

A inferência local com var chegou no Java 10.

## Para que serve

Use `var` em variáveis locais quando o inicializador já comunica o tipo e a declaração ficaria longa, como na criação de um mapa com vários parâmetros genéricos. Um nome descritivo para a variável ajuda quando a expressão de inicialização é uma chamada de método.

## Como funciona

Em `var itens = new ArrayList<String>()`, o compilador deduz um tipo estático a partir do inicializador e aplica as regras de tipos normalmente nas operações seguintes. O uso de `<>` sem um tipo-alvo pode inferir `Object` para o argumento genérico. A declaração com `var` depende de uma expressão de inicialização que forneça um tipo.

## Exemplos

Uma lista inferida de String contém io e nio.

**Atenção.** Var sem inicializador ou inicializado somente com null não informa um tipo. new ArrayList<>() sem contexto infere ArrayList<Object>.

- [Código dos exemplos](InferenciaLocal.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/modernos/inferencia/InferenciaLocalTest.java)

```bash
./mvnw -Dtest=InferenciaLocalTest test
```

## Exercício

Conte todos os itens com laço aprimorado usando var e uma lista de listas de String.

Resultado esperado. As sublistas de tamanhos 1 e 2 somam 3.

[Solução em `contar`](InferenciaLocal.java#L30) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/modernos/inferencia/InferenciaLocalTest.java#L21)
