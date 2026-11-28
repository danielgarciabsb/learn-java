# Model–View–Controller

Spring MVC encaminha a requisição para o controller. O controller chama o modelo, escreve a lista no atributo `assuntos` e escolhe a vista `catalogo`. Thymeleaf lê o atributo e renderiza os itens no servidor.

- [Modelo](Catalogo.java) contém os assuntos e as regras de seleção.
- [Controller](CatalogoController.java) transforma a categoria da requisição em uma consulta ao modelo.
- [Vista Thymeleaf](../../../../../../resources/templates/catalogo.html) renderiza a lista e os links de filtro.
- [Testes com MockMvc](../../../../../../../../src/test/java/org/aprenderjava/padroes/complementares/mvc/CatalogoMvcTest.java) verificam o modelo, o HTML e os erros.

## Para que serve

Use MVC em aplicações que recebem requisições e apresentam dados em uma interface. Num catálogo de produtos, o controller recebe o filtro da URL, o modelo fornece os dados e aplica as regras de seleção, e a vista renderiza a lista. Mudanças no HTML ficam concentradas na vista.

## Como funciona

O Spring MVC encaminha o `GET /mvc` ao método anotado com `@GetMapping`. O controller consulta o catálogo e adiciona os resultados ao `Model` com a chave `assuntos`. O nome `catalogo` resolve o template Thymeleaf, que itera sobre o atributo para escrever o HTML devolvido na resposta.

## Exemplos

`GET /mvc` mostra os quatro assuntos. `GET /mvc?categoria=java` mostra os dois assuntos de Java, e `GET /mvc?categoria=padroes` mostra Builder e Strategy. Uma categoria desconhecida ou vazia retorna HTTP 400.

**Atenção.** A vista apresenta os dados. A regra que decide o que entra na lista pertence ao modelo.

```bash
./mvnw -Dtest=CatalogoMvcTest test
./mvnw spring-boot:run
```

Com a aplicação iniciada, abra [o catálogo local](http://127.0.0.1:8080/mvc).

## Exercício

Adicione o filtro opcional de categoria e cubra o comportamento para uma categoria desconhecida.

Resultado esperado. Cada filtro exibe apenas sua categoria, omitir o filtro mantém todos os assuntos e uma categoria desconhecida devolve HTTP 400.

[Abrir a solução no modelo](Catalogo.java#L33) e acompanhar sua chamada e o tratamento de erro no [controller](CatalogoController.java). Consulte também o [teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/complementares/mvc/CatalogoMvcTest.java#L42).
