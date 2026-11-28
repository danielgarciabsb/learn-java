# Tipos selados

Modela um domínio com um conjunto controlado de implementações. Permits lista os subtipos diretos admitidos. Uma classe concreta deve declarar final, sealed ou non-sealed conforme sua intenção. Records são implicitamente finais.

Tipos selados tornaram-se definitivos no Java 17.

## Exemplos

O resultado de uma importação pode ser Sucesso ou Falha, e a reflexão confirma exatamente os dois subtipos.

**Atenção.** Uma hierarquia selada é útil quando quem define o domínio também controla suas variantes. Um novo subtipo afeta consumidores que tratam todas as variantes.

- [Código dos exemplos](HierarquiaSelada.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/modernos/selados/HierarquiaSeladaTest.java)

```bash
./mvnw -Dtest=HierarquiaSeladaTest test
```

## Exercício

Use a hierarquia para representar uma importação recusada e obter sua descrição.

Resultado esperado. A falha de arquivo vazio devolve falha: arquivo vazio.

[Solução em `descreverFalha`](HierarquiaSelada.java#L29) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/modernos/selados/HierarquiaSeladaTest.java#L21)
