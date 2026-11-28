# Flyweight

Compartilha o estado intrínseco de vários objetos leves. Um Glifo contém o caractere imutável e vive no cache da FabricaGlifos. A posição pertence a Ocorrencia e varia para cada uso.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Flyweight quando muitos objetos repetem os mesmos dados e essa repetição tem um custo relevante de memória. Num mapa com milhares de marcadores, os marcadores de um mesmo tipo podem compartilhar o ícone e o estilo, enquanto cada marcador mantém sua própria coordenada.

## Como funciona

Separe o estado intrínseco, compartilhável e estável, do estado extrínseco, que varia a cada ocorrência. A fábrica usa uma chave para devolver a instância já criada quando os dados compartilháveis são iguais. No capítulo, a chave é a letra. A posição fica no objeto que representa a ocorrência.

## Exemplos

Duas ocorrências de J compartilham a mesma instância.

**Atenção.** Estado variável, como a posição, pertence ao contexto. Um cache precisa de política de tamanho em domínios grandes.

- [Código dos exemplos](Flyweight.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/flyweight/FlyweightTest.java)

```bash
./mvnw -Dtest=FlyweightTest test
```

## Exercício

Represente o mesmo J nas posições 0 e 3 sem misturar as coordenadas.

Resultado esperado. As posições distintas produzem J@0 e J@3.

[Solução em `posicionarGlifo`](Flyweight.java#L30) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/flyweight/FlyweightTest.java#L21)
