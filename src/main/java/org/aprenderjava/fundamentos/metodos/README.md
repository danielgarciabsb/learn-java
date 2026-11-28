# Métodos, escopo, static e final

Demonstra sobrecarga, parâmetros, escopo local e membros de instância e estáticos. Métodos sobrecarregados têm listas de parâmetros distintas. Java passa argumentos por valor, inclusive quando copia uma referência. Uma variável final é atribuída uma vez.

## Para que serve

Use métodos para dar nome a operações como `calcularFrete` e reutilizá-las. A sobrecarga oferece a mesma operação para entradas diferentes. Use membros `static` quando a operação independe do estado de um objeto, e `final` para impedir a reatribuição de uma variável, como um limite configurado.

## Como funciona

O compilador resolve uma sobrecarga a partir dos tipos dos argumentos e das assinaturas disponíveis. Cada parâmetro recebe uma cópia do valor passado, inclusive quando o valor é uma referência. O estado `static` pertence à classe, estado de instância pertence ao objeto e `final` em uma referência fixa qual objeto a variável aponta após a atribuição.

## Exemplos

Os exemplos sobrecarregam descrever para int e String e mostram o parâmetro primitivo com escopo local.

**Atenção.** O tipo de retorno sozinho não distingue sobrecargas. Uma referência final pode apontar para um objeto mutável.

- [Código dos exemplos](MetodosEEscopo.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/fundamentos/metodos/MetodosEEscopoTest.java)

```bash
./mvnw -Dtest=MetodosEEscopoTest test
```

## Exercício

Calcule a soma com varargs, inclusive sem argumentos.

Resultado esperado. A soma de 2, 3 e 5 é 10 e a soma vazia é 0.

[Solução em `somar`](MetodosEEscopo.java#L49) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/fundamentos/metodos/MetodosEEscopoTest.java#L23)
