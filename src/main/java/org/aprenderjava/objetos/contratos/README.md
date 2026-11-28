# Imutabilidade e contratos de valor

Modela chaves de valor, ordenação natural e cópia defensiva. Objetos iguais precisam ter o mesmo hashCode. A comparação deve ser coerente com equals quando o tipo é usado em conjuntos ordenados e conjuntos de hash.

## Para que serve

Use objetos de valor para representar dados comparados pelo conteúdo, como um código de produto. `equals` e `hashCode` sustentam operações de busca em coleções de hash, e `compareTo` define uma ordem natural, como produto e versão. Cópias defensivas protegem instantâneos, como a lista de itens de um pedido fechado.

## Como funciona

Estruturas de hash usam `hashCode()` para localizar candidatos e `equals()` para confirmar a igualdade. Por isso, objetos iguais precisam ter o mesmo hash, e objetos diferentes podem compartilhar um hash. Um conjunto ordenado usa o resultado zero da comparação para decidir equivalência. Ao usar a mesma chave nos dois tipos de coleção, mantenha a ordem coerente com a igualdade.

## Exemplos

Chaves equivalentes são reconhecidas por HashSet e TreeSet.

**Atenção.** Campos usados por equals e hashCode não devem mudar enquanto o objeto serve de chave.

- [Código dos exemplos](ContratosDeValor.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/objetos/contratos/ContratosDeValorTest.java)

```bash
./mvnw -Dtest=ContratosDeValorTest test
```

## Exercício

Crie um instantâneo da lista e prove que é imutável e independente da origem.

Resultado esperado. O instantâneo contém somente Java e rejeita a inclusão de outro item.

[Solução em `copiarTemas`](ContratosDeValor.java#L36) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/objetos/contratos/ContratosDeValorTest.java#L22)
