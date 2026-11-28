# Builder

Constrói uma configuração em etapas e valida a montagem no fim. O Montador guarda escolhas intermediárias e entrega uma Consulta imutável. O nome é obrigatório e o limite pode ficar no padrão. Nesta variante fluente, o cliente faz o papel de diretor ao escolher a sequência de montagem.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Builder para montar um objeto com vários parâmetros opcionais ou escolhas que precisam ser validadas em conjunto. Um cliente HTTP, por exemplo, pode exigir um endereço e permitir configurar timeout, cabeçalhos e política de redirecionamento em etapas nomeadas antes de construir a configuração.

## Exemplos

Uma consulta chamada cursos vem com limite 10 por padrão.

**Atenção.** Valide as invariantes ao construir. Uma API fluente pode admitir etapas em ordens diferentes.

- [Código dos exemplos](Builder.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/criacionais/builder/BuilderTest.java)

```bash
./mvnw -Dtest=BuilderTest test
```

## Exercício

Acrescente a configuração de um limite positivo e demonstre 25.

Resultado esperado. A consulta cursos tem limite 25 e limite zero gera IllegalArgumentException.

[Solução em `consultaPersonalizada`](Builder.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/criacionais/builder/BuilderTest.java#L19)
