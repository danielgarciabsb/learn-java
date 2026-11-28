# Model–View–Controller

MVC separa uma aplicação em três responsabilidades. O **Model** cuida dos dados e das regras, a **View** cuida da apresentação e o **Controller** coordena a resposta às ações do usuário.

## Para que serve

Use MVC quando a mesma regra de negócio pode atender diferentes telas ou quando os dados e a apresentação mudam em ritmos diferentes. A seleção de produtos de um catálogo, por exemplo, pode ser reaproveitada em uma página de resultados e em uma lista de sugestões. Cada vista organiza a apresentação para o seu contexto.

## Como funciona

### M — Model (Modelo)

Representa os dados e as regras do domínio. Neste exemplo, `Catalogo` mantém a lista de assuntos e decide quais pertencem à categoria solicitada. Uma categoria desconhecida resulta em `IllegalArgumentException`. [Modelo do catálogo](Catalogo.java)

### V — View (Vista)

Define como os dados são apresentados ao usuário. No exemplo, o template Thymeleaf `catalogo.html` lê o atributo `assuntos`, gera um item HTML para cada assunto e renderiza os links de filtro. [Vista do catálogo](../../../../../../resources/templates/catalogo.html)

### C — Controller (Controlador)

Recebe a entrada do usuário, chama o modelo e escolhe como devolver a resposta. No exemplo, `CatalogoController` lê o parâmetro `categoria` da URL, chama `Catalogo.listar(categoria)` e retorna o nome da vista `catalogo`. Ele também traduz uma categoria inválida em HTTP 400. [Controller do catálogo](CatalogoController.java)

O parâmetro `Model` do Spring é o objeto usado pelo controller para levar atributos à vista. Neste capítulo, ele transporta a lista com a chave `assuntos`. A classe `Catalogo` representa o modelo do domínio e contém a regra de filtragem.

Quando um caso de uso exige coordenar entidades ou confirmar várias mudanças no banco, o controller pode delegá-lo a um service. Veja como essa divisão funciona no exemplo de reserva de estoque. [Capítulo de services Spring](../../../persistencia/servicos/README.md)

## Exemplos

`GET /mvc` mostra os quatro assuntos. `GET /mvc?categoria=java` mostra os dois assuntos de Java, e `GET /mvc?categoria=padroes` mostra Builder e Strategy. Uma categoria desconhecida ou vazia retorna HTTP 400.

Ao receber `GET /mvc?categoria=java`, o controller repassa `java` ao modelo. O modelo devolve os dois assuntos selecionados, o controller coloca essa lista no atributo `assuntos` e a vista gera o HTML. Os testes conferem os atributos entregues à vista, o HTML e os erros. [Testes com MockMvc](../../../../../../../../src/test/java/org/aprenderjava/padroes/complementares/mvc/CatalogoMvcTest.java)

```bash
./mvnw -Dtest=CatalogoMvcTest test
./mvnw spring-boot:run
```

Com a aplicação iniciada, abra [o catálogo local](http://127.0.0.1:8080/mvc).

## Exercício

Adicione o filtro opcional de categoria e cubra o comportamento para uma categoria desconhecida.

Resultado esperado. Cada filtro exibe apenas sua categoria, omitir o filtro mantém todos os assuntos e uma categoria desconhecida devolve HTTP 400.

[Abrir a solução no modelo](Catalogo.java#L33) e acompanhar sua chamada e o tratamento de erro no [controller](CatalogoController.java). Consulte também o [teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/complementares/mvc/CatalogoMvcTest.java#L42).
