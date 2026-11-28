# Bridge

Separa a abstração de exibição do mecanismo de renderização. Cartao e CartaoDestacado compõem um Renderizador. O destaque altera o texto enquanto os renderizadores alteram seu formato.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Bridge quando duas dimensões de um sistema precisam evoluir separadamente. Por exemplo, alertas informativos e urgentes podem ser enviados por e-mail ou SMS. Cada tipo de alerta cuida do conteúdo, e cada canal cuida do envio. A aplicação combina as duas escolhas ao montar o alerta.

## Como funciona

A abstração mantém uma referência para a interface que implementa parte do trabalho. As variantes da abstração podem ajustar seus próprios dados e delegar pelo mesmo contrato. No capítulo, o cartão destacado acrescenta seu rótulo, e o renderizador continua responsável por produzir a saída no formato escolhido.

## Exemplos

O cartão simples usa renderização em texto, e o destacado combina com os dois renderizadores.

**Atenção.** Uma abstração que verifica tipos concretos do renderizador reintroduz o acoplamento.

- [Código dos exemplos](Bridge.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/bridge/BridgeTest.java)

```bash
./mvnw -Dtest=BridgeTest test
```

## Exercício

Combine o cartão destacado com um renderizador entre colchetes.

Resultado esperado. O resultado é [Destaque: Java].

[Solução em `renderizarDestacado`](Bridge.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/bridge/BridgeTest.java#L19)
