# Observer

Notifica assinantes quando o publicador emite um evento. Boletim guarda observadores registrados e os chama com o tema. O assinante decide o que fazer ao receber uma publicação.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Exemplos

Um observador recebe Java quando o boletim publica.

**Atenção.** Assinaturas que não são encerradas mantêm observadores referenciados. Este exemplo entrega eventos de forma síncrona.

- [Código dos exemplos](Observer.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/observer/ObserverTest.java)

```bash
./mvnw -Dtest=ObserverTest test
```

## Exercício

Cancele uma inscrição antes de publicar um segundo evento.

Resultado esperado. O assinante recebe Java, mas não recebe JVM após cancelar.

[Solução em `cancelarInscricao`](Observer.java#L31) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/observer/ObserverTest.java#L21)
