# Persistência e regras de negócio com Spring

Persistência permite guardar o estado da aplicação e consultá-lo em operações futuras. Nesta trilha, um catálogo tem produtos e categorias. O estoque pode ser reservado em lote, e o lote inteiro deve falhar quando um dos itens fica sem unidades suficientes.

## Onde fica cada responsabilidade

| Peça | Responsabilidade no exemplo |
| --- | --- |
| Controller | Receber a requisição, entregar os dados ao service e escolher como responder. O capítulo de MVC mostra a camada web. |
| Service | Coordenar o caso de uso e definir o limite da transação. `EstoqueService.reservar()` busca os produtos e aplica a reserva como uma única operação. |
| Entidade | Representar estado persistente e proteger as regras que dependem desse estado. `Produto.baixarEstoque()` valida a quantidade e preserva o estoque não negativo. |
| DAO ou repositório | Encapsular o acesso aos dados. `ProdutoDao` escreve uma consulta JPQL, e `ProdutoRepository` usa os recursos do Spring Data JPA. |
| JPA e Hibernate | JPA define o contrato de mapeamento e persistência. Hibernate é o provedor que implementa esse contrato, gerencia entidades e executa SQL via JDBC. |
| DTO | Carregar os dados que atravessam a fronteira da camada. `ProdutoResumo` entrega ao chamador apenas os campos necessários ao catálogo. |

O fluxo de escrita começa no teste de integração, que chama o bean `EstoqueService` do Spring. O service lê os dados pelo repositório e aplica a regra nas entidades gerenciadas. Ao terminar, o Hibernate sincroniza as alterações no commit e o Spring devolve o controle ao chamador. Uma falha na reserva provoca rollback do lote. O exemplo roda no mesmo projeto Spring Boot com H2 embutido. Os dados duram enquanto o banco em memória estiver ativo. [Auto-configuração de bancos SQL](https://docs.spring.io/spring-boot/reference/data/sql.html)

## Capítulos

- [Entidades JPA e relacionamentos](entidades/README.md)
- [Hibernate e o contexto de persistência](hibernate/README.md)
- [DAO com EntityManager e JPQL](dao/README.md)
- [Repositórios Spring Data JPA](repositorios/README.md)
- [Services Spring, regras de negócio e transações](servicos/README.md)

Execute os cinco capítulos a partir da raiz do projeto.

```bash
./mvnw '-Dtest=ProdutoTest,ContextoDePersistenciaTest,ProdutoDaoTest,ProdutoRepositoryTest,EstoqueServiceTest' test
```

[Capítulo JDBC](../apis/jdbc/README.md) · [Capítulo MVC](../padroes/complementares/mvc/README.md) · [Voltar à trilha completa](../../../../../../README.md)
