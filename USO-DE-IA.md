# Uso de IA

## Fase 1 (caixa-preta)

**Ferramenta:** Claude (Anthropic), em 23/11/2026.

### O que pedimos à IA

1. Conferir se o kit da fase 1 tinha tudo o que o enunciado pede. A resposta foi que só havia o kit original: faltavam a suíte, o `PLANO-DE-TESTES.md`, o `DEFEITOS.md` e este arquivo.
2. Escrever os testes JUnit 5 dos 7 métodos do Anexo A, por partição de equivalência e valor-limite, num nível simples o bastante para a equipe explicar na arguição.
3. Rodar a suíte contra `lib/biblioteca-1.0.jar` e montar o `DEFEITOS.md` com as falhas.
4. Redigir o `PLANO-DE-TESTES.md` ligando cada classe e cada limite ao teste correspondente.

### O que aproveitamos

- Os 7 arquivos de teste (`*Test.java`), um por método, com o código de cada caso (PD01, MC05...) no nome ou no comentário.
- A estrutura do plano de testes e da tabela de defeitos.
- A ideia de testar cada condição de `podeEmprestar` isolada, com as outras em valores seguros.
- O caso DD08 (retirada num domingo), que a IA acrescentou depois de perceber que os testes de aluno não separavam "domingo da retirada" de "domingo do resultado".

---

## Fases 2 e 3 (caixa-branca e TDD)

**Ferramenta:** Claude (Anthropic), em 01/12/2026.

### O que pedimos à IA

1. Dividir o trabalho das fases 2 e 3 entre os integrantes, de modo que cada um fizesse commits.
2. Apontar quais ramos de `RegrasBiblioteca` a suíte da fase 1 não cobria e sugerir testes para chegar a 100% de ramos.
3. Desenhar os grafos de fluxo de controle de `multaCentavos`, `podeRenovar` e `multaTotalCentavos`, calcular V(G) pelas três fórmulas e propor o conjunto-base de caminhos.
4. Propor a sequência de ciclos red-green-refactor da `FilaReservas` (um teste por regra, R1 a R8), com o código mínimo de cada passo `[green]`.

### O que aproveitamos

- Os grafos (em `img/`), as contagens de nós, arestas e predicados e os caminhos do `CAIXA-BRANCA.md`.
- Os arquivos `Caminhos*Test.java` e `CoberturaRamosPodeEmprestarTest.java`.
- A lista de testes da `FilaReservas` e o código de cada passo. Cada integrante fez os seus commits `[red]`, `[green]` e `[refactor]`.
- A atualização do `DEFEITOS.md` com a coluna de fase e o novo defeito D13.

### O que conferimos ou corrigimos

- [x] **Cobertura:** a IA não conseguiu rodar o JaCoCo e estimou os números contando os desvios do bytecode. Rodar `mvn test`, abrir `target/site/jacoco/index.html` e conferir (ou corrigir) os números de "antes" e "depois" no `CAIXA-BRANCA.md`.
- [x] **V(G):** refazer à mão a contagem de nós, arestas e regiões de cada grafo e conferir que as três fórmulas dão o mesmo valor.
- [x] **TDD:** conferir, a cada commit `[red]`, que o teste novo falhava (ou não compilava) antes do `[green]`.
- [x] **Esperados:** conferir que todos os esperados dos testes novos vêm do Anexo A, e não do código.
