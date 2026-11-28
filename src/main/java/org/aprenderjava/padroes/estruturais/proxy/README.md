# Proxy

Controla o acesso a um objeto mantendo a mesma interface. DocumentoProtegido implementa Documento. Ele verifica a permissão do usuário antes de delegar ao documento real.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Proxy para intermediar o acesso a um objeto pela mesma interface. Um visualizador pode apresentar uma imagem no documento e usar um proxy que só carrega o arquivo quando a imagem precisa ser exibida. A criação tardia fica encapsulada na camada que controla o acesso.

## Exemplos

O usuário leitor obtém o conteúdo Java.

**Atenção.** O proxy precisa evitar invocar o objeto real quando o acesso for negado.

- [Código dos exemplos](Proxy.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/proxy/ProxyTest.java)

```bash
./mvnw -Dtest=ProxyTest test
```

## Exercício

Recuse um visitante e prove que o documento real não foi lido.

Resultado esperado. A chamada lança SecurityException e o contador de leituras permanece zero.

[Solução em `impedirLeitura`](Proxy.java#L25) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/proxy/ProxyTest.java#L19)
