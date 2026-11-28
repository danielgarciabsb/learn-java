# Padrões comportamentais

São chamados comportamentais porque organizam como os objetos colaboram em execução. Eles definem quem recebe uma solicitação, quem decide o que fazer, como os participantes se comunicam e onde ficam as regras que podem mudar.

Observer avisa os interessados quando um evento ocorre. Strategy deixa uma etapa a cargo do algoritmo escolhido. State delega uma operação ao estado atual do objeto, que pode decidir também qual será o próximo estado. Em cada caso, a colaboração determina o comportamento observável do sistema.

## Capítulos

- [Chain of Responsibility](chainofresponsibility/README.md) — encaminha uma solicitação por uma cadeia de tratadores.
- [Command](command/README.md) — transforma uma ação em um objeto que pode ser registrado, enfileirado ou desfeito.
- [Interpreter](interpreter/README.md) — atribui a cada nó da expressão a avaliação de uma regra da linguagem.
- [Iterator](iterator/README.md) — controla o avanço da leitura mantendo a posição de cada percurso.
- [Mediator](mediator/README.md) — concentra as regras de comunicação em um mediador.
- [Memento](memento/README.md) — permite restaurar um estado anterior por meio de um instantâneo.
- [Observer](observer/README.md) — notifica um conjunto de interessados quando ocorre um evento.
- [State](state/README.md) — delega operações ao estado atual e encapsula as transições.
- [Strategy](strategy/README.md) — delega uma etapa a um algoritmo escolhido pelo cliente.
- [Template Method](templatemethod/README.md) — fixa a sequência de um algoritmo e deixa etapas específicas para as subclasses.
- [Visitor](visitor/README.md) — aplica operações próprias a cada tipo de elemento por duplo despacho.

[Visão geral dos padrões de projeto](../README.md)
