# Abstract Factory

Cria famílias de componentes compatíveis. FabricaTela oferece operações para criar botão e menu. Cada fábrica concreta fornece todos os produtos de um tema.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Abstract Factory quando vários objetos precisam pertencer à mesma família. Um editor com suporte a diferentes plataformas pode criar menus, diálogos e barras de ferramentas pela fábrica da plataforma escolhida. O código que monta a janela usa os mesmos contratos e recebe componentes compatíveis.

## Como funciona

A interface da fábrica tem um método para cada categoria de produto. Cada fábrica concreta implementa todos esses métodos e entrega uma família coerente. O cliente recebe uma fábrica e trata botões e menus pelos contratos dos produtos. Trocar a fábrica altera a família inteira, e acrescentar uma categoria de produto exige atualizar o contrato e as fábricas.

## Exemplos

O cliente recebe botão e menu claros sem escolher classes individuais.

**Atenção.** Acrescentar um novo tipo de produto exige estender todas as fábricas.

- [Código dos exemplos](AbstractFactory.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/criacionais/abstractfactory/AbstractFactoryTest.java)

```bash
./mvnw -Dtest=AbstractFactoryTest test
```

## Exercício

Crie a família escura e passe-a ao mesmo cliente.

Resultado esperado. A tela contém botão escuro e menu escuro.

[Solução em `montarTelaEscura`](AbstractFactory.java#L25) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/criacionais/abstractfactory/AbstractFactoryTest.java#L21)
