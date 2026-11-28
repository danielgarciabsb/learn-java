# I/O, NIO e codificação

Escreve e lê texto com Path, Files, buffers e charset explícito. Path descreve a localização, Files fornece operações e BufferedReader pode ler linha a linha. asReadOnlyBuffer protege contra escrita através daquela vista. O charset padrão do JDK passou a UTF-8 no Java 18.

Files.readString e writeString chegaram no Java 11. ByteBuffer.slice(int, int) chegou no Java 13 e o padrão UTF-8 no 18 (JEP 400).

## Para que serve

Use `Path` e `Files` para ler configurações, importar CSVs, listar diretórios e gravar relatórios. Especificar UTF-8 ajuda a manter os acentos quando um arquivo passa entre sistemas. Use buffers quando precisar manipular os bytes diretamente, como ao ler um trecho de um cabeçalho binário.

## Como funciona

`Path` representa a localização e `Files` usa o provedor do sistema de arquivos para executar operações. O charset define como converter caracteres em bytes e vice-versa. Em `ByteBuffer.slice`, a vista tem seu próprio cursor e compartilha a região de bytes especificada com a origem.

## Exemplos

O texto ação atravessa escrita e leitura em UTF-8. A vista de ByteBuffer extrai 2 e 3 de {1, 2, 3, 4}.

**Atenção.** A vista de um buffer compartilha os bytes; proteger a vista contra escrita não torna os bytes originais imutáveis.

- [Código dos exemplos](ArquivosECodificacao.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/apis/arquivos/ArquivosECodificacaoTest.java)

```bash
./mvnw -Dtest=ArquivosECodificacaoTest test
```

## Exercício

Leia a primeira linha não vazia de um arquivo com try-with-resources.

Resultado esperado. Para uma primeira linha vazia seguida de Java, devolva Java. Para arquivo vazio, devolva Optional.empty().

[Solução em `primeiraLinhaUtil`](ArquivosECodificacao.java#L59) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/apis/arquivos/ArquivosECodificacaoTest.java#L30)
