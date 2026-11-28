# JPMS, requires e exports

Resolve e carrega dois módulos nomeados numa camada própria. module-info.java declara dependências com requires e pacotes públicos com exports. O exemplo usa ModuleFinder para descobrir os módulos, resolve a configuração e cria uma camada. O teste compila os [dois módulos didáticos](../../../../../../../src/test/resources/jpms) com o javac.

O Java Platform Module System chegou no Java 9.

## Para que serve

Use módulos nomeados quando uma biblioteca precisa publicar sua API e manter os pacotes de implementação encapsulados. Uma biblioteca de relatórios pode exportar a interface pública e declarar as dependências com `requires`, deixando formatadores internos acessíveis apenas ao próprio módulo.

## Como funciona

`requires` cria a relação de leitura entre módulos. `exports` permite que módulos leitores acessem os tipos públicos de um pacote. Um pacote interno fica encapsulado mesmo quando suas classes são públicas. No exemplo, `ModuleFinder` localiza descritores e uma `ModuleLayer` carrega a biblioteca e o consumidor a partir da configuração resolvida.

## Exemplos

O módulo consumidor usa a API exportada da biblioteca e produz Tema: Java.

**Atenção.** Classes públicas em pacotes internos continuam encapsuladas pelo módulo. Acesso reflexivo profundo exige uma política própria, como opens.

- [Código dos exemplos](ModulosJpms.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/jvm/jpms/ModulosJpmsTest.java)

```bash
./mvnw -Dtest=ModulosJpmsTest test
```

## Exercício

Consulte se a biblioteca exporta curso.api e curso.interno para o consumidor.

Resultado esperado. curso.api é acessível e curso.interno não é exportado.

[Solução em `exportadoAoConsumidor`](ModulosJpms.java#L48) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/jvm/jpms/ModulosJpmsTest.java#L46)
