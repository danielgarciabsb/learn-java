# Entidades JPA e relacionamentos

Uma entidade JPA é um objeto com identidade persistente. O provedor usa o mapeamento da classe para carregar e salvar seu estado em um banco de dados. No catálogo, dois produtos podem compartilhar o mesmo nome e continuar sendo produtos distintos porque têm identificadores diferentes.

## Para que serve

Use entidades para representar informações que precisam ser consultadas ou alteradas pelo sistema, como o saldo de estoque de um produto. A entidade também é um lugar para regras que podem ser decididas usando seu próprio estado. Por exemplo, o produto permite baixar exatamente o saldo disponível e rejeita uma retirada que deixaria o saldo negativo.

## Como funciona

- `@Entity` declara a classe persistente, e `@Table` escolhe a tabela usada no mapeamento. `@Id` identifica a chave, e `@GeneratedValue(strategy = IDENTITY)` delega a geração ao banco. Como `@Id` está no campo, o provedor usa acesso pelos campos.
- O construtor `protected` sem argumentos permite que o provedor materialize a entidade. O construtor público recebe os valores necessários para criar um produto válido no código da aplicação.
- `@ManyToOne` indica que muitos produtos podem pertencer a uma mesma categoria. `@JoinColumn` mapeia a chave estrangeira `categoria_id` no lado de `Produto`. A associação é obrigatória e não tem cascata de persistência, por isso o teste que usa o banco persiste a categoria antes do produto.
- `FetchType.LAZY` solicita o carregamento sob demanda. `@Version` permite ao provedor identificar uma gravação com versão desatualizada e prevenir a perda silenciosa de uma atualização concorrente.

A relação é unidirecional no exemplo. O produto conhece sua categoria. Para navegar também da categoria aos produtos, uma coleção com `@OneToMany(mappedBy = "categoria")` representa o lado inverso. O campo `Produto.categoria` continua sendo o lado que controla a chave estrangeira. Cascata propaga operações do contexto pela associação. Para uma coleção cujos elementos pertencem exclusivamente ao pai, `orphanRemoval` permite excluir um elemento removido da relação. Categorias são compartilhadas entre produtos, então sua persistência e remoção têm ciclo de vida próprio. [Relacionamentos na especificação Jakarta Persistence](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2.html)

A especificação define o contrato das anotações e os requisitos das entidades. O comportamento do contexto e o controle de versão são verificados no capítulo de Hibernate. [Especificação Jakarta Persistence](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2.html) · [Capítulo de Hibernate](../hibernate/README.md)

## Exemplos

Crie um produto com estoque 5 e associe-o a uma categoria. Antes da persistência, os IDs gerados pelo banco ainda estão nulos. Depois, peça uma baixa inválida e confira que o estoque permanece em 5.

- [Entidade Produto](Produto.java)
- [Entidade Categoria](Categoria.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/persistencia/entidades/ProdutoTest.java)

```bash
./mvnw -Dtest=ProdutoTest test
```

## Exercício

Tente reservar 6 unidades de um produto com estoque 5. Em seguida, reserve exatamente 5.

Resultado esperado. A primeira tentativa lança uma exceção e a segunda zera o estoque.

[Solução em `baixarEstoque`](Produto.java#L65) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/persistencia/entidades/ProdutoTest.java#L29)
