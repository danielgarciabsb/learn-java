# Generics, bounds e wildcards

Define tipos parametrizados e separa quem produz dados de quem os recebe. Uma lista de Integer não é uma lista de Number. Usamos extends para ler valores de um subtipo e super para escrever em um destino que aceita um supertipo.

## Para que serve

Use generics para escrever estruturas e operações reaproveitáveis com verificação de tipos em compilação. Um `Repositorio<Pedido>` pode compartilhar a mesma interface que um `Repositorio<Cliente>`. Limites com `extends` e `super` são úteis quando um método precisa aceitar fontes e destinos relacionados, como ler inteiros e copiá-los para uma lista de números.

## Como funciona

`List<Integer>` e `List<Number>` são tipos distintos. Com `List<? extends Number>`, a leitura é segura como `Number`, enquanto a escrita fica restrita pelo subtipo desconhecido. Com `List<? super Integer>`, inserir um `Integer` é seguro e a leitura é garantida como `Object`. A assinatura de `copiar` usa essas duas regras para ligar origem e destino.

## Exemplos

Soma 2, 3 e 4, e copia uma lista de Integer para uma lista de Number.

**Atenção.** Tipos raw contornam a verificação estática e podem esconder ClassCastException.

- [Código dos exemplos](TiposGenericos.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/dados/generics/TiposGenericosTest.java)

```bash
./mvnw -Dtest=TiposGenericosTest test
```

## Exercício

Modele uma Caixa genérica e escreva uma função que obtém o valor com fallback quando a lista está vazia.

Resultado esperado. Uma lista vazia usa o fallback Java.

[Solução em `primeiraOuPadrao`](TiposGenericos.java#L40) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/dados/generics/TiposGenericosTest.java#L25)
