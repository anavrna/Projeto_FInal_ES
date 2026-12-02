# Fase 2 — Caixa-branca

Com o código-fonte liberado, medimos o que a suíte da fase 1 deixou de exercitar e completamos a suíte. **Resultado: a cobertura de ramos de `RegrasBiblioteca` subiu de 92% para 100%**, e um teste novo revelou um defeito que a fase 1 não tinha encontrado (D13).

Os resultados esperados continuam vindo da **especificação (Anexo A)**. O código só serve para escolher **quais** entradas testar.

---

## 1. Cobertura de `RegrasBiblioteca` (JaCoCo)

Relatório gerado com `mvn test` em `target/site/jacoco/index.html`.

| Momento | Instruções | Ramos |
|---|---|---|
| **Antes** (só a suíte da fase 1) | 184 de 187 (98%) | 37 de 40 (92%) |
| **Depois** (fase 1 + testes da fase 2) | 187 de 187 (100%) | 40 de 40 (100%) |

### Os 3 ramos que a fase 1 não cobria

| Método | Ramo não coberto | Por que a fase 1 não chegou lá | Teste novo |
|---|---|---|---|
| `podeEmprestar` | `emprestimosAtivos <= limite` **falso** | Na fase 1 testamos até ativos = limite, nunca acima | `CR_PE1` (aluno com 4 ativos) |
| `podeEmprestar` | `!possuiAtraso` **falso** | Por causa do `\|\|`, esse lado só é avaliado quando a multa é ≥ 1000, e nunca testamos multa alta **com** atraso | `CR_PE2` (multa 1000 e atraso) |
| `multaTotalCentavos` | `total > TETO_MULTA_TOTAL_CENTAVOS` **verdadeiro** | Por causa do D11 (o laço começa em `i = 1`), as somas da fase 1 nunca passaram de 10000 | `CB_MT4` (`{30, 30, 30, 30}`) |

### O que a cobertura NÃO mostra

100% de ramos não significa sistema sem defeitos. Defeitos **por omissão** não têm ramo para cobrir: não há `if` que verifique dias negativos (D6), multa negativa (D8) ou elemento negativo (D12). Esses só foram encontrados pela caixa-preta, comparando com a especificação.

---

## 2. Complexidade ciclomática

**Convenção (a da aula):** cada `if`, `for`, `while`, `case` e operador ternário é um **nó predicado**. `&&` e `||` dentro de uma condição não contam, nem chamadas a outros métodos (`exigirTipo`, `Math.max`, `multaCentavos`).

**As três fórmulas:**

- V(G) = E − N + 2 (E = arestas, N = nós)
- V(G) = P + 1 (P = nós predicados)
- V(G) = R (R = regiões do grafo, contando a região de fora)

Quando o método tem mais de uma saída (`throw` e `return`), as duas levam a um nó final único.

| Método | N | E | P | Regiões | E − N + 2 | P + 1 | V(G) |
|---|---|---|---|---|---|---|---|
| `multaCentavos` | 6 | 7 | 2 | 3 | 7 − 6 + 2 = 3 | 2 + 1 = 3 | **3** |
| `podeRenovar` | 7 | 8 | 2 | 3 | 8 − 7 + 2 = 3 | 2 + 1 = 3 | **3** |
| `multaTotalCentavos` | 9 | 11 | 3 | 4 | 11 − 9 + 2 = 4 | 3 + 1 = 4 | **4** |

---

### 2.1 `multaCentavos` — V(G) = 3

![Grafo de multaCentavos](img/grafo-multaCentavos.png)

- **Nós (6):** 1 a 6, conforme a legenda.
- **Arestas (7):** 1→2, 1→3, 2→3, 3→4, 3→5, 4→6, 5→6.
- **Nós predicados (2):** 1 (`if tipo == PROFESSOR`) e 3 (`if dias <= 11`).
- **Regiões (3):** a de dentro de 1-2-3, a de dentro de 3-4-6-5 e a região de fora.

**Conjunto-base de caminhos**

| Caminho | Nós | Entrada | Esperado (Anexo A) | Obtido | Teste |
|---|---|---|---|---|---|
| C1 | 1-3-4-6 | ALUNO, 5 dias | 500 | 500 | `CB_MC1` |
| C2 | 1-3-5-6 | ALUNO, 12 dias | 1400 | 1400 | `CB_MC2` |
| C3 | 1-2-3-4-6 | PROFESSOR, 8 dias | 500 (8 − 3 = 5 dias) | **600** | `CB_MC3` (falha: D5) |

Cada caminho acrescenta pelo menos uma aresta nova: C2 acrescenta 3→5 e 5→6; C3 acrescenta 1→2 e 2→3.

---

### 2.2 `podeRenovar` — V(G) = 3

![Grafo de podeRenovar](img/grafo-podeRenovar.png)

- **Nós (7):** 1 a 7 (7 = fim, para onde vão o `throw` e o `return`).
- **Arestas (8):** 1→2, 1→3, 2→7, 3→4, 3→5, 4→6, 5→6, 6→7.
- **Nós predicados (2):** 1 (`if renovacoesFeitas < 0`) e 3 (ternário `tipo == PROFESSOR ? 4 : 2`). O `return` com `&&` não conta, pela convenção.
- **Regiões (3):** a de dentro de 1-3-…-7-2, a de dentro de 3-4-6-5 e a região de fora.

**Conjunto-base de caminhos**

| Caminho | Nós | Entrada | Esperado (Anexo A) | Obtido | Teste |
|---|---|---|---|---|---|
| C1 | 1-2-7 | ALUNO, −1 | exceção | exceção | `CB_PR1` |
| C2 | 1-3-4-6-7 | PROFESSOR, 3 renovações | false | **true** | `CB_PR2` (falha: D9) |
| C3 | 1-3-5-6-7 | ALUNO, 1 renovação | true | true | `CB_PR3` |

---

### 2.3 `multaTotalCentavos` — V(G) = 4

![Grafo de multaTotalCentavos](img/grafo-multaTotalCentavos.png)

- **Nós (9):** 1 a 9 (9 = fim).
- **Arestas (11):** 1→2, 1→3, 2→9, 3→4, 4→5, 5→4, 4→6, 6→7, 6→8, 7→8, 8→9.
- **Nós predicados (3):** 1 (`if lista == null`), 4 (`for`) e 6 (`if total > 10000`).
- **Regiões (4):** a do laço 4-5, a de 6-7-8, a de 1-…-9-2 e a região de fora.

**Conjunto-base de caminhos**

| Caminho | Nós | Entrada | Esperado (Anexo A) | Obtido | Teste |
|---|---|---|---|---|---|
| C1 | 1-2-9 | `null` | exceção | exceção | `CB_MT1` |
| C2 | 1-3-4-6-8-9 | `{}` | 0 | 0 | `CB_MT2` |
| C3 | 1-3-4-5-4-6-8-9 | `{5, 12}` | 1900 | **1400** | `CB_MT3` (falha: D11) |
| C4 | 1-3-4-5-4-6-7-8-9 | `{30, 30, 30, 30}` | 10000 | **5000** | `CB_MT4` (falha: **D13, novo**) |

**Observação:** como o laço começa em `i = 1`, uma lista de um elemento **não entra** no laço. Por isso os caminhos C3 e C4 usam pelo menos 2 elementos. Isso só dá para saber olhando o código.

---

## 3. Testes adicionados na fase 2

| Arquivo | Testes | Objetivo |
|---|---|---|
| `CaminhosMultaCentavosTest` | CB_MC1 a CB_MC3 | Um teste por caminho do conjunto-base |
| `CaminhosPodeRenovarTest` | CB_PR1 a CB_PR3 | Um teste por caminho do conjunto-base |
| `CaminhosMultaTotalCentavosTest` | CB_MT1 a CB_MT4 | Um teste por caminho do conjunto-base |
| `CoberturaRamosPodeEmprestarTest` | CR_PE1, CR_PE2 | Cobrir os 2 ramos de `podeEmprestar` que faltavam |

Suíte de `RegrasBiblioteca` depois da fase 2: **104 casos, 60 passam e 44 falham**. Com os 10 testes da `FilaReservas` (fase 3), o `mvn test` mostra **114 testes e 44 falhas**.
