# Command

Encapsula uma ação e seus argumentos como objeto. AdicionarTexto é um comando que conhece o editor e o fragmento. O Teclado é o invocador e chama executar e desfazer sem conhecer a edição.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Command quando uma ação precisa ser representada como dado para entrar em uma fila, ter histórico ou poder ser desfeita. Um editor pode transformar cada clique de formatação em um comando que guarda o documento, o trecho selecionado e as informações necessárias para desfazer a mudança.

## Como funciona

O comando reúne o receptor e os argumentos necessários para executar uma ação. O invocador conhece as operações `executar()` e `desfazer()` e registra as ações concluídas. Para desfazer edições em sequência, retira o comando mais recente do histórico e o invoca com as informações que o próprio comando guardou.

## Exemplos

O comando acrescenta Java. O resultado pertence ao editor.

**Atenção.** Para desfazer corretamente, registre a ordem real de execução e guarde o estado necessário.

- [Código dos exemplos](Command.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/command/CommandTest.java)

```bash
./mvnw -Dtest=CommandTest test
```

## Exercício

Execute dois comandos e desfaça o último.

Resultado esperado. Após Java seguido de espaço e 21, o desfazer deixa Java.

[Solução em `desfazerEdicao`](Command.java#L28) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/command/CommandTest.java#L19)
