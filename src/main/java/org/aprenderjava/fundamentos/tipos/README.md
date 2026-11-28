# Tipos, variáveis e instanciação

Demonstra como valores primitivos e referências se comportam. Uma declaração introduz um nome e seu tipo. A expressão new cria um objeto e chama seu construtor. Copiar uma referência faz duas variáveis apontarem para o mesmo objeto.

## Para que serve

Use tipos primitivos para valores simples, como a quantidade de itens de um carrinho. Use referências quando uma variável precisa apontar para um objeto com estado e comportamento. Por exemplo, `new Pedido()` cria um pedido, e duas variáveis que apontam para ele observam as mesmas alterações.

## Como funciona

Uma variável primitiva contém o próprio valor. Uma variável de referência contém a referência a um objeto ou `null`. A expressão `new` aloca a instância, executa a inicialização e o construtor e, quando a construção termina com sucesso, devolve a referência. Atribuir uma referência a outra variável cria um segundo caminho para o mesmo objeto, como acontece com as duas caixas do exemplo.

## Exemplos

O exemplo copia um int, cria uma caixa com new, copia a referência e altera o objeto pela segunda variável.

**Atenção.** Uma variável local precisa ser inicializada antes da leitura. Desreferenciar null lança NullPointerException.

- [Código dos exemplos](TiposEInstancias.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/fundamentos/tipos/TiposEInstanciasTest.java)

```bash
./mvnw -Dtest=TiposEInstanciasTest test
```

## Exercício

Crie duas caixas com o mesmo valor e altere apenas a primeira.

Resultado esperado. As referências são diferentes e a segunda caixa preserva 3.

[Solução em `criarObjetosIndependentes`](TiposEInstancias.java#L32) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/fundamentos/tipos/TiposEInstanciasTest.java#L21)
