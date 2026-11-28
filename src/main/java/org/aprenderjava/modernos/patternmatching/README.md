# Record patterns e switch com padrões

Decompõe records em um switch com padrões aninhados. O switch pode combinar record patterns, guardas when e tratamento explícito de null. A hierarquia selada permite verificar exaustividade em compilação.

Record patterns e pattern matching para switch se tornaram definitivos no Java 21.

## Para que serve

Use padrões de record e `switch` ao receber variantes de eventos com dados diferentes. Um processador de encomendas pode extrair o número e a data de um evento de envio e usar uma guarda para escolher o tratamento especial de uma entrega expressa.

## Como funciona

O `switch` testa padrões na ordem dos casos aplicáveis. Um record pattern usa os componentes declarados para decompor o valor, e a guarda `when` é avaliada após a correspondência do padrão. Um caso mais amplo colocado antes de um caso dominado pode tornar o segundo inalcançável e causar erro de compilação.

## Exemplos

Uma aula Java de 20 minutos se torna Java (20 min). Um grupo com duração total zero é rotulado como vazio.

**Atenção.** Coloque o caso guardado específico antes do padrão geral correspondente. Se null fizer parte do domínio, trate-o explicitamente.

- [Código dos exemplos](PadroesEstruturais.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/modernos/patternmatching/PadroesEstruturaisTest.java)

```bash
./mvnw -Dtest=PadroesEstruturaisTest test
```

## Exercício

Acrescente uma variante com um grupo de aulas e use um padrão aninhado para ler tema e duração.

Resultado esperado. Um grupo com a aula JVM de 15 minutos resulta em grupo: JVM (15 min).

[Solução em `descrever`](PadroesEstruturais.java#L17) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/modernos/patternmatching/PadroesEstruturaisTest.java#L21)
