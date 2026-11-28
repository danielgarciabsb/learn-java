# Prototype

Cria um objeto com base em um exemplar configurado. Um Roteiro conhece como copiá-lo. A cópia personalizada parte do estado do protótipo e pode evoluir independentemente.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Prototype quando criar uma configuração do zero custa trabalho ou quando já existe um exemplar adequado. Em um editor de apresentações, duplicar um slide permite reaproveitar sua composição e editar a cópia. O protótipo define como copiar os componentes que podem mudar.

## Como funciona

O próprio protótipo define como obter uma nova instância no mesmo estado inicial. O método `copiar()` pode reutilizar valores imutáveis e precisa decidir como copiar cada parte mutável. No exemplo, uma nova lista separa as mudanças do novo roteiro, enquanto as referências às strings podem ser compartilhadas.

## Exemplos

O roteiro padrão contém fundamentos e a cópia recebe coleções.

**Atenção.** Copiar a referência ou a lista superficialmente pode compartilhar estado mutável. Aqui os itens da lista são strings imutáveis.

- [Código dos exemplos](Prototype.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/criacionais/prototype/PrototypeTest.java)

```bash
./mvnw -Dtest=PrototypeTest test
```

## Exercício

Personalize duas cópias do mesmo protótipo com assuntos diferentes.

Resultado esperado. Uma cópia contém fundamentos e threads, e a outra contém fundamentos e testes.

[Solução em `personalizarDuasCopias`](Prototype.java#L29) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/criacionais/prototype/PrototypeTest.java#L21)
