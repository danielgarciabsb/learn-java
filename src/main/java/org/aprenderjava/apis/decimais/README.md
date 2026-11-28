# BigDecimal e arredondamento

Representa cálculos decimais com precisão controlada. Construa valores a partir de String e escolha o arredondamento para divisões. A escala representa quantas casas são mantidas.

## Para que serve

Use `BigDecimal` quando a quantidade de casas e a regra de arredondamento importam, como em impostos, preços e parcelas. Defina o momento de arredondar segundo a regra do negócio. Ao dividir um pagamento em parcelas, verifique também como distribuir o resto para preservar o total.

## Exemplos

0.10 + 0.20 resulta em 0.30 e 1.0 e 1.00 ocupam a mesma posição na ordenação.

**Atenção.** Equals considera a escala e compareTo compara o valor numérico. Divisão inexata sem arredondamento pode falhar.

- [Código dos exemplos](DecimaisExatos.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/apis/decimais/DecimaisExatosTest.java)

```bash
./mvnw -Dtest=DecimaisExatosTest test
```

## Exercício

Divida um valor igualmente entre várias partes, arredondando cada cota a duas casas. Aqui o exercício ignora o eventual resto.

Resultado esperado. 10.00 dividido por 3 produz 3.33.

[Solução em `calcularCota`](DecimaisExatos.java#L40) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/apis/decimais/DecimaisExatosTest.java#L22)
