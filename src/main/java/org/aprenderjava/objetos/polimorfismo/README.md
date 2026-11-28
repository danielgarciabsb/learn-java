# Encapsulamento, composição, herança e polimorfismo

Calcula áreas de figuras através de um contrato compartilhado. A interface declara a operação, a classe abstrata centraliza o nome e o retângulo especializa o cálculo. O catálogo compõe figuras e chama a implementação através da interface.

## Para que serve

Modele comportamentos intercambiáveis por uma interface, como `MeioDePagamento` para cartão e transferência. Cada implementação protege seu próprio estado, enquanto o checkout trabalha com o contrato comum. A composição encaixa o meio de pagamento no checkout, e a herança é útil quando as variantes realmente compartilham um contrato e comportamento.

## Como funciona

A variável pode ter o tipo da interface enquanto guarda uma referência a um objeto concreto. Para métodos de instância sobrescritos, o Java escolhe a implementação pelo tipo do objeto em execução. Um campo privado impede acesso direto por clientes e permite que a classe concentre as mudanças de estado em operações que verificam suas regras.

## Exemplos

A área total de um retângulo 3 × 4 e de uma figura de área fixa 5 é 17.

**Atenção.** Uma subclasse deve preservar o contrato da superclasse.

- [Código dos exemplos](Polimorfismo.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/objetos/polimorfismo/PolimorfismoTest.java)

```bash
./mvnw -Dtest=PolimorfismoTest test
```

## Exercício

Adicione um triângulo com base e altura encapsuladas.

Resultado esperado. Com base 3 e altura 4 o triângulo contribui com área 6.

[Solução em `areaDeTriangulo`](Polimorfismo.java#L27) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/objetos/polimorfismo/PolimorfismoTest.java#L19)
