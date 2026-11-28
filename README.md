# Aprender Java 8 a 21

Projeto de estudo em português para aprender ou revisar Java, do primeiro `new` a threads virtuais e padrões de projeto. Cada capítulo tem exemplos em Java com Javadoc, resultados esperados, testes executáveis e um exercício com solução.

## Começar

Selecione um **JDK 21** como SDK do projeto e como JDK do Maven na IDE. No terminal, ajuste `JAVA_HOME` para apontar para a pasta do JDK 21 e coloque seu diretório `bin` no `PATH`. O Maven Wrapper baixa a versão do Maven definida no projeto quando necessário. No Windows, use `mvnw.cmd`.

```bash
export JAVA_HOME="/caminho/do/jdk-21"
export PATH="$JAVA_HOME/bin:$PATH"
./mvnw -version
./mvnw clean verify
./mvnw -Dtest=TiposEInstanciasTest test
```

Comece por **Para que serve** para entender quando aplicar o assunto. Em **Como funciona**, veja o mecanismo, as garantias e os limites. Depois, execute o teste e tente resolver o exercício antes de consultar a solução. Na IDE, também é possível rodar cada classe JUnit diretamente.

Para abrir o capítulo de MVC no navegador, execute `./mvnw spring-boot:run` e acesse [o catálogo local](http://127.0.0.1:8080/mvc). O mesmo catálogo está no JAR gerado pelo build.

```bash
java -jar target/aprender-java-1.0.0.jar
```

O comando `./mvnw javadoc:javadoc` gera a documentação Java da trilha estável em `target/reports/apidocs/index.html`.

## Trilha em ordem de estudo

### Fundamentos

Reúne os elementos usados em qualquer programa Java. Você aprende a representar dados com tipos e variáveis, a criar objetos com `new` e a usar condições, laços e métodos para controlar o que o programa faz.

[Guia de fundamentos](src/main/java/org/aprenderjava/fundamentos/README.md)

- [Tipos, variáveis e instanciação](src/main/java/org/aprenderjava/fundamentos/tipos/README.md)
- [Operadores, conversões e boxing](src/main/java/org/aprenderjava/fundamentos/operadores/README.md)
- [String, Unicode e StringBuilder](src/main/java/org/aprenderjava/fundamentos/strings/README.md)
- [Arrays e matrizes](src/main/java/org/aprenderjava/fundamentos/arrays/README.md)
- [Controle de fluxo](src/main/java/org/aprenderjava/fundamentos/controle/README.md)
- [Métodos, escopo, static e final](src/main/java/org/aprenderjava/fundamentos/metodos/README.md)

### Orientação a objetos e exceções

Mostra como dividir um problema em objetos que cuidam de seus próprios dados e cooperam por meio de métodos e interfaces. As exceções entram nesse desenho como parte do contrato de uma operação, pois indicam como ela comunica uma falha ao chamador.

[Guia de orientação a objetos](src/main/java/org/aprenderjava/objetos/README.md)

- [Encapsulamento, composição, herança e polimorfismo](src/main/java/org/aprenderjava/objetos/polimorfismo/README.md)
- [Enums e classes internas](src/main/java/org/aprenderjava/objetos/enums/README.md)
- [Imutabilidade e contratos de valor](src/main/java/org/aprenderjava/objetos/contratos/README.md)
- [Exceções e recursos](src/main/java/org/aprenderjava/objetos/excecoes/README.md)

### Estruturas de dados e algoritmos

Uma estrutura de dados define como os valores ficam organizados. Um algoritmo define os passos para operar sobre eles. Os capítulos juntam essas duas ideias para explicar por que a escolha entre uma lista, um mapa, uma árvore ou um grafo afeta o custo de buscar, ordenar ou percorrer os dados.

[Guia de estruturas de dados](src/main/java/org/aprenderjava/dados/README.md)

- [Generics, bounds e wildcards](src/main/java/org/aprenderjava/dados/generics/README.md)
- [List, Set, Map, Queue, Deque e heap](src/main/java/org/aprenderjava/dados/collections/README.md)
- [Busca e ordenação](src/main/java/org/aprenderjava/dados/algoritmos/README.md)
- [Árvores binárias de busca](src/main/java/org/aprenderjava/dados/arvores/README.md)
- [Grafos, BFS e DFS](src/main/java/org/aprenderjava/dados/grafos/README.md)

### Programação funcional

É chamada funcional porque usa funções como parte da solução. Uma lambda pode representar uma regra de filtragem, uma transformação ou um critério de ordenação, e essas operações podem ser combinadas para processar os dados. `Optional` permite aplicar operações semelhantes a um resultado que pode estar ausente.

[Guia de programação funcional](src/main/java/org/aprenderjava/funcional/README.md)

- [Lambdas e referências a métodos](src/main/java/org/aprenderjava/funcional/lambdas/README.md)
- [Optional](src/main/java/org/aprenderjava/funcional/optional/README.md)
- [Streams, collectors e paralelismo](src/main/java/org/aprenderjava/funcional/streams/README.md)

### APIs do JDK e execução na JVM

As APIs do JDK oferecem recursos prontos para tarefas como trabalhar com datas, arquivos, HTTP e SQL. Os capítulos sobre execução explicam como a JVM carrega o código, organiza a memória e produz informações de diagnóstico. O grupo reúne o que a plataforma oferece à aplicação e o que acontece ao executá-la.

[Guia das APIs do JDK](src/main/java/org/aprenderjava/apis/README.md) · [Guia de execução na JVM](src/main/java/org/aprenderjava/jvm/README.md)

- [BigDecimal e arredondamento](src/main/java/org/aprenderjava/apis/decimais/README.md)
- [Datas, relógios e fusos](src/main/java/org/aprenderjava/apis/datas/README.md)
- [Expressões regulares](src/main/java/org/aprenderjava/apis/regex/README.md)
- [I/O, NIO e codificação](src/main/java/org/aprenderjava/apis/arquivos/README.md)
- [Cliente HTTP do JDK](src/main/java/org/aprenderjava/apis/http/README.md)
- [JDBC, parâmetros e transações](src/main/java/org/aprenderjava/apis/jdbc/README.md)
- [Anotações e reflexão](src/main/java/org/aprenderjava/apis/reflexao/README.md)
- [JPMS, requires e exports](src/main/java/org/aprenderjava/jvm/jpms/README.md)
- [JVM, class loading, memória e JFR](src/main/java/org/aprenderjava/jvm/execucao/README.md)

### Persistência e regras de negócio com Spring

Mostra como mapear objetos para tabelas, encapsular o acesso ao banco e coordenar operações de negócio. Um catálogo de estoque liga as entidades JPA ao Hibernate, compara um DAO manual com um repositório Spring Data e reserva lotes em um service transacional. O projeto usa H2 em memória.

[Guia de persistência e regras de negócio](src/main/java/org/aprenderjava/persistencia/README.md)

- [Entidades JPA e relacionamentos](src/main/java/org/aprenderjava/persistencia/entidades/README.md)
- [Hibernate e o contexto de persistência](src/main/java/org/aprenderjava/persistencia/hibernate/README.md)
- [DAO com EntityManager e JPQL](src/main/java/org/aprenderjava/persistencia/dao/README.md)
- [Repositórios Spring Data JPA](src/main/java/org/aprenderjava/persistencia/repositorios/README.md)
- [Services Spring, regras de negócio e transações](src/main/java/org/aprenderjava/persistencia/servicos/README.md)

### Linguagem e bibliotecas modernas

Reúne recursos incorporados em versões posteriores ao Java 8. Alguns mudam como se escreve o código, como `var`, records e padrões em `switch`. Outros acrescentam operações às bibliotecas, como formatação compacta de números e acesso às extremidades de coleções sequenciadas.

[Guia de recursos modernos](src/main/java/org/aprenderjava/modernos/README.md)

- [Fábricas de coleções imutáveis](src/main/java/org/aprenderjava/modernos/fabricascolecoes/README.md)
- [Inferência local com var](src/main/java/org/aprenderjava/modernos/inferencia/README.md)
- [Formatação compacta de números](src/main/java/org/aprenderjava/modernos/numeroscompactos/README.md)
- [Expressões switch e yield](src/main/java/org/aprenderjava/modernos/switchexpressao/README.md)
- [Text blocks](src/main/java/org/aprenderjava/modernos/textblocks/README.md)
- [Records e pattern matching com instanceof](src/main/java/org/aprenderjava/modernos/records/README.md)
- [Tipos selados](src/main/java/org/aprenderjava/modernos/selados/README.md)
- [Conversões float16](src/main/java/org/aprenderjava/modernos/float16/README.md)
- [Record patterns e switch com padrões](src/main/java/org/aprenderjava/modernos/patternmatching/README.md)
- [Coleções sequenciadas](src/main/java/org/aprenderjava/modernos/sequenciadas/README.md)

### Concorrência

Concorrência é a capacidade de fazer várias tarefas progredirem durante o mesmo período, como atender outras requisições enquanto uma aguarda o banco. Este grupo explica como executar e compor tarefas, coordenar o acesso a dados compartilhados e diagnosticar esperas, tentativas repetidas e esgotamento de capacidade.

[Guia de concorrência](src/main/java/org/aprenderjava/concorrencia/README.md)

- [Threads, Runnable e interrupção](src/main/java/org/aprenderjava/concorrencia/threads/README.md)
- [Executores, Callable e Future](src/main/java/org/aprenderjava/concorrencia/future/README.md)
- [Saturação de pools e backpressure](src/main/java/org/aprenderjava/concorrencia/saturacao/README.md)
- [CompletableFuture](src/main/java/org/aprenderjava/concorrencia/completable/README.md)
- [Condições de corrida, sincronização e visibilidade](src/main/java/org/aprenderjava/concorrencia/sincronizacao/README.md)
- [Fork/Join](src/main/java/org/aprenderjava/concorrencia/forkjoin/README.md)
- [Locks, deadlock e prevenção](src/main/java/org/aprenderjava/concorrencia/deadlock/README.md)
- [Thread starvation e acesso justo](src/main/java/org/aprenderjava/concorrencia/starvation/README.md)
- [Livelock](src/main/java/org/aprenderjava/concorrencia/livelock/README.md)
- [Threads virtuais](src/main/java/org/aprenderjava/concorrencia/virtuais/README.md)

### Padrões criacionais

O catálogo GoF divide seus 23 padrões em três famílias. Os **criacionais** organizam a criação de objetos. A questão é quem decide a classe concreta, quais etapas montam a instância e quando ela pode ser reutilizada. Factory Method delega a escolha do produto a uma subclasse, enquanto Builder concentra a montagem em etapas. [Catálogo GoF](https://www.informit.com/store/design-patterns-elements-of-reusable-object-oriented-9780201633610)

[Visão geral dos padrões](src/main/java/org/aprenderjava/padroes/README.md) · [Guia dos criacionais](src/main/java/org/aprenderjava/padroes/criacionais/README.md)

- [Abstract Factory](src/main/java/org/aprenderjava/padroes/criacionais/abstractfactory/README.md)
- [Builder](src/main/java/org/aprenderjava/padroes/criacionais/builder/README.md)
- [Factory Method](src/main/java/org/aprenderjava/padroes/criacionais/factorymethod/README.md)
- [Prototype](src/main/java/org/aprenderjava/padroes/criacionais/prototype/README.md)
- [Singleton](src/main/java/org/aprenderjava/padroes/criacionais/singleton/README.md)

### Padrões estruturais

São chamados **estruturais** porque organizam como classes e objetos se encaixam para formar uma estrutura maior. Adapter encaixa um componente existente no contrato esperado pelo cliente. Facade oferece uma interface mais simples para usar vários subsistemas em conjunto.

[Guia dos estruturais](src/main/java/org/aprenderjava/padroes/estruturais/README.md)

- [Adapter](src/main/java/org/aprenderjava/padroes/estruturais/adapter/README.md)
- [Bridge](src/main/java/org/aprenderjava/padroes/estruturais/bridge/README.md)
- [Composite](src/main/java/org/aprenderjava/padroes/estruturais/composite/README.md)
- [Decorator](src/main/java/org/aprenderjava/padroes/estruturais/decorator/README.md)
- [Facade](src/main/java/org/aprenderjava/padroes/estruturais/facade/README.md)
- [Flyweight](src/main/java/org/aprenderjava/padroes/estruturais/flyweight/README.md)
- [Proxy](src/main/java/org/aprenderjava/padroes/estruturais/proxy/README.md)

### Padrões comportamentais

São chamados **comportamentais** porque organizam o que acontece quando os objetos trabalham juntos. Eles tratam de quem toma uma decisão, quem executa uma etapa e como uma solicitação ou evento chega a outros objetos. Observer define como os assinantes recebem uma notificação, enquanto Strategy deixa a execução de uma etapa a cargo do algoritmo escolhido.

[Guia dos comportamentais](src/main/java/org/aprenderjava/padroes/comportamentais/README.md)

- [Chain of Responsibility](src/main/java/org/aprenderjava/padroes/comportamentais/chainofresponsibility/README.md)
- [Command](src/main/java/org/aprenderjava/padroes/comportamentais/command/README.md)
- [Interpreter](src/main/java/org/aprenderjava/padroes/comportamentais/interpreter/README.md)
- [Iterator](src/main/java/org/aprenderjava/padroes/comportamentais/iterator/README.md)
- [Mediator](src/main/java/org/aprenderjava/padroes/comportamentais/mediator/README.md)
- [Memento](src/main/java/org/aprenderjava/padroes/comportamentais/memento/README.md)
- [Observer](src/main/java/org/aprenderjava/padroes/comportamentais/observer/README.md)
- [State](src/main/java/org/aprenderjava/padroes/comportamentais/state/README.md)
- [Strategy](src/main/java/org/aprenderjava/padroes/comportamentais/strategy/README.md)
- [Template Method](src/main/java/org/aprenderjava/padroes/comportamentais/templatemethod/README.md)
- [Visitor](src/main/java/org/aprenderjava/padroes/comportamentais/visitor/README.md)

### Padrões complementares

Este grupo amplia a trilha com dois exemplos de escopos diferentes. Simple Factory centraliza a escolha de uma implementação no código. MVC organiza, na escala de uma aplicação, as responsabilidades do modelo, da vista e do controlador.

[Guia dos complementares](src/main/java/org/aprenderjava/padroes/complementares/README.md)

- [Simple Factory](src/main/java/org/aprenderjava/padroes/complementares/simplefactory/README.md)
- [Model–View–Controller](src/main/java/org/aprenderjava/padroes/complementares/mvc/README.md)

## Índice por versão

A tabela indica quando os recursos selecionados ficaram disponíveis na versão estável. O projeto inteiro é compilado e testado com JDK 21. Os capítulos também apresentam conceitos anteriores ao Java 8 em que a linguagem se apoia.

| Java | Recursos para praticar |
| --- | --- |
| 8 | [Lambdas](src/main/java/org/aprenderjava/funcional/lambdas/README.md) · [Streams](src/main/java/org/aprenderjava/funcional/streams/README.md) · [Optional](src/main/java/org/aprenderjava/funcional/optional/README.md) · [java.time](src/main/java/org/aprenderjava/apis/datas/README.md) · [CompletableFuture](src/main/java/org/aprenderjava/concorrencia/completable/README.md) |
| 9 | [JPMS](src/main/java/org/aprenderjava/jvm/jpms/README.md) · [List.of, Set.of e Map.of](src/main/java/org/aprenderjava/modernos/fabricascolecoes/README.md) |
| 10 | [var](src/main/java/org/aprenderjava/modernos/inferencia/README.md) · [List.copyOf](src/main/java/org/aprenderjava/modernos/fabricascolecoes/README.md) |
| 11 | [HttpClient](src/main/java/org/aprenderjava/apis/http/README.md) · [Files.readString e writeString](src/main/java/org/aprenderjava/apis/arquivos/README.md) |
| 12 | [Formatação compacta de números](src/main/java/org/aprenderjava/modernos/numeroscompactos/README.md) |
| 13 | [ByteBuffer.slice(int, int)](src/main/java/org/aprenderjava/apis/arquivos/README.md) |
| 14 | [Expressões switch](src/main/java/org/aprenderjava/modernos/switchexpressao/README.md) |
| 15 | [Text blocks e String.formatted](src/main/java/org/aprenderjava/modernos/textblocks/README.md) |
| 16 | [Records e padrões para instanceof](src/main/java/org/aprenderjava/modernos/records/README.md) |
| 17 | [Tipos selados](src/main/java/org/aprenderjava/modernos/selados/README.md) |
| 18 | [UTF-8 como charset padrão](src/main/java/org/aprenderjava/apis/arquivos/README.md) |
| 19 | [Future.resultNow e Future.state](src/main/java/org/aprenderjava/concorrencia/future/README.md) |
| 20 | [Conversão float16](src/main/java/org/aprenderjava/modernos/float16/README.md) |
| 21 | [Record patterns e switch com padrões](src/main/java/org/aprenderjava/modernos/patternmatching/README.md) · [Coleções sequenciadas](src/main/java/org/aprenderjava/modernos/sequenciadas/README.md) · [Threads virtuais](src/main/java/org/aprenderjava/concorrencia/virtuais/README.md) |

## Laboratório preview do Java 21

Este grupo explora recursos que o JDK 21 disponibilizou em caráter experimental, como concorrência estruturada, memória estrangeira e novas formas de escrever padrões. O perfil `preview` acrescenta os exemplos e testes à suíte. O JDK precisa ser da versão 21 para compilar e executar essa sintaxe específica. A saída do perfil fica em `target/preview`.

[Guia do laboratório preview](src/preview/java/org/aprenderjava/preview/README.md)

```bash
./mvnw -Ppreview verify
./mvnw -Ppreview -Dtest=ConcorrenciaEstruturadaTest test
./mvnw -Ppreview javadoc:javadoc
```

- [String Templates (Java 21 preview)](src/preview/java/org/aprenderjava/preview/stringtemplates/README.md)
- [Foreign Function & Memory (Java 21 preview)](src/preview/java/org/aprenderjava/preview/memoriaestrangeira/README.md)
- [Padrões e variáveis sem nome (Java 21 preview)](src/preview/java/org/aprenderjava/preview/semnome/README.md)
- [Classes sem nome e main de instância (Java 21 preview)](src/preview/java/org/aprenderjava/preview/maininstancia/README.md)
- [Scoped Values (Java 21 preview)](src/preview/java/org/aprenderjava/preview/scopedvalues/README.md)
- [Structured Concurrency (Java 21 preview)](src/preview/java/org/aprenderjava/preview/estruturada/README.md)

## Referências

- [Evolução da linguagem Java por versão](https://docs.oracle.com/en/java/javase/21/language/java-language-changes-release.html)
- [Mudanças no JDK por versão](https://docs.oracle.com/en/java/javase/21/migrate/significant-changes-jdk-release.html)
- [APIs preview do Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/preview-list.html)
- [Catálogo original dos padrões GoF](https://www.informit.com/store/design-patterns-elements-of-reusable-object-oriented-9780201633610)
