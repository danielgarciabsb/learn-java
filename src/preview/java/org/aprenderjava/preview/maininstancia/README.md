# Classes sem nome e main de instância (Java 21 preview)

Demonstra duas formas de inicialização com o lançador do JDK. Uma classe nomeada pode oferecer um main de instância. No modo fonte, também se pode omitir a declaração da classe. O exemplo usa a [fonte Ola.java](../../../../../test/resources/maininstancia/Ola.java).

JEP 445, primeira preview no JDK 21.

## Exemplos

O arquivo-fonte com classe sem nome imprime Java 21.

**Atenção.** A classe sem nome pertence ao pacote sem nome e é executada como fonte com as opções de preview.

- [Código dos exemplos](MainDeInstancia.java)
- [Testes do capítulo](../../../../../../../src/preview/test/java/org/aprenderjava/preview/maininstancia/MainDeInstanciaTest.java)

```bash
./mvnw -Ppreview -Dtest=MainDeInstanciaTest test
```

## Exercício

Escreva um main de instância em uma classe nomeada e leia seu próprio estado.

Resultado esperado. O lançador instancia a classe e o main imprime Classe nomeada: Java.

[Solução em `main`](MainDeInstancia.java#L13) · [Teste do exercício](../../../../../../../src/preview/test/java/org/aprenderjava/preview/maininstancia/MainDeInstanciaTest.java#L53)
