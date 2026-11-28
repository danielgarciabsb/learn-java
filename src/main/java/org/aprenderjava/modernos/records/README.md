# Records e pattern matching com instanceof

Modela valores transparentes e extrai uma referência tipada com instanceof. O record fornece acessores, equals, hashCode e toString a partir dos componentes. A variável de padrão fica disponível onde o compilador sabe que o teste teve sucesso.

Records e pattern matching para instanceof se tornaram definitivos no Java 16.

## Para que serve

Use um `record` para dados que circulam juntos, como uma coordenada, o resultado de uma consulta ou um DTO. Use um padrão em `instanceof` quando receber um valor de tipo mais geral e precisar agir após reconhecer o seu tipo, como ao extrair os dados de um evento específico.

## Como funciona

Os componentes de um `record` originam campos privados finais e métodos de acesso. O construtor compacto pode validar ou ajustar os argumentos antes de o compilador atribuí-los aos campos. Em `objeto instanceof Aula aula`, o compilador só dá acesso a `aula` nos caminhos em que o teste garantiu o tipo.

## Exemplos

O record de Aula com tema Java e duração 20 gera o rótulo Java (20 min). Uma entrada de outro tipo é ignorada.

**Atenção.** Um record é superficialmente imutável. Se um componente for uma coleção mutável, aplique cópia defensiva.

- [Código dos exemplos](RegistrosETipos.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/modernos/records/RegistrosETiposTest.java)

```bash
./mvnw -Dtest=RegistrosETiposTest test
```

## Exercício

Valide que uma aula tem duração positiva utilizando um construtor compacto.

Resultado esperado. Duração zero lança IllegalArgumentException e dois registros equivalentes são iguais.

[Solução em `Aula`](RegistrosETipos.java#L30) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/modernos/records/RegistrosETiposTest.java#L22)
