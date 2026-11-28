# Memento

Salva o estado de um objeto para restaurá-lo posteriormente. O Editor produz um Estado opaco. O Histórico guarda snapshots e pede ao Editor para restaurar. Apenas o Editor conhece o conteúdo interno.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Memento para restaurar o estado anterior de um objeto sem expor como ele armazena os dados. Um editor pode guardar uma revisão antes de aplicar alterações a um documento e recuperá-la depois. O histórico guarda a revisão e o editor interpreta o conteúdo.

## Como funciona

O originador cria um instantâneo que contém os dados necessários para reverter uma mudança. O cuidador guarda o instantâneo por um contrato opaco e o devolve ao originador ao restaurar. O formato interno fica sob responsabilidade do originador e, se houver campos mutáveis, ele precisa capturar uma cópia que preserve o estado do momento.

## Exemplos

Depois de trocar Java por JVM, restaurar o snapshot recupera Java.

**Atenção.** Em estados mutáveis, copie os dados relevantes. O histórico também consome memória.

- [Código dos exemplos](Memento.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/memento/MementoTest.java)

```bash
./mvnw -Dtest=MementoTest test
```

## Exercício

Guarde dois snapshots e restaure as duas revisões em ordem inversa.

Resultado esperado. As revisões recuperadas são Java 21 e Java.

[Solução em `percorrerHistorico`](Memento.java#L31) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/memento/MementoTest.java#L21)
