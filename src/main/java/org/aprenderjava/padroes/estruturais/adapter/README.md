# Adapter

Adapta uma interface existente a um contrato esperado pelo cliente. O serviço legado recebe metros inteiros. O cliente espera quilômetros decimais. Adaptador implementa a interface do cliente e converte a unidade antes de delegar.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Exemplos

A distância 1,5 km chega ao serviço como 1500 m.

**Atenção.** Declare a política de arredondamento ou rejeite unidades que o serviço não comporte.

- [Código dos exemplos](Adapter.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/adapter/AdapterTest.java)

```bash
./mvnw -Dtest=AdapterTest test
```

## Exercício

Verifique que o adaptador arredonda uma distância com fração de metro para o metro mais próximo.

Resultado esperado. O serviço recebe 1235 m para 1,2346 km.

[Solução em `arredondarMedicao`](Adapter.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/adapter/AdapterTest.java#L19)
