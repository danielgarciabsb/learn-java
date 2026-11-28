# Conversões float16

Converte números de ponto flutuante entre float e IEEE 754 binary16. Float.floatToFloat16 produz um short com os bits do formato de meia precisão. Float.float16ToFloat interpreta esses bits como um número.

As duas operações de conversão foram adicionadas ao Java 20.

## Para que serve

Use representações de meia precisão quando um dispositivo, arquivo ou protocolo exige IEEE 754 `binary16`, como um buffer para processamento gráfico. Essas conversões permitem ler e escrever os bits esperados, desde que a aplicação aceite a perda de precisão envolvida.

## Como funciona

`Float.floatToFloat16` arredonda o valor para a representação binária de 16 bits e devolve esse conjunto de bits em um `short`. `Float.float16ToFloat` interpreta esses bits e reconstrói o valor. Como `binary16` tem menos bits de significando, números próximos podem produzir o mesmo código, como ocorre com `1.0001f` e `1.0f` no capítulo.

## Exemplos

O valor 1,5 é representável em meia precisão e volta exatamente.

**Atenção.** O short contém bits, então seu valor como inteiro tem outro significado. Muitos valores representáveis em float exigem arredondamento em binary16.

- [Código dos exemplos](MeiaPrecisao.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/modernos/float16/MeiaPrecisaoTest.java)

```bash
./mvnw -Dtest=MeiaPrecisaoTest test
```

## Exercício

Faça a conversão ida e volta de 1,0001 e mostre a perda de precisão.

Resultado esperado. O valor volta como 1,0.

[Solução em `idaEVolta`](MeiaPrecisao.java#L24) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/modernos/float16/MeiaPrecisaoTest.java#L19)
