# Defeitos encontrados

| Fase | Suíte | Casos | Passam | Falham | Defeitos novos |
|---|---|---|---|---|---|
| 1 (caixa-preta) | testes da fase 1 | 92 | 52 | 40 | D1 a D12 |
| 2 (caixa-branca) | fase 1 + testes de caminho e de ramo | 104 | 60 | 44 | **D13** |

A coluna **Fase** indica em que fase cada falha e cada defeito foram encontrados.

O esperado vem sempre do Anexo A. Cada linha abaixo é uma falha observada. A última coluna agrupa as falhas que parecem ter **a mesma causa** (D1, D2, ...). Na fase 1 o agrupamento era uma hipótese pelo comportamento; na fase 2 confirmamos a causa de cada defeito no código (seção "Defeitos").

| # | Fase | Método | Entrada | Esperado | Obtido | Classe / limite / caminho que gerou o teste | Teste | Defeito |
|---|---|---|---|---|---|---|---|---|
| 1 | 1 | prazoDias | VISITANTE | 7 | 10 | classe "visitante" | PD03 | D1 |
| 2 | 1 | dataDevolucao | PROFESSOR, 06/11/2026 | 07/12/2026 | 06/12/2026 | resultado no domingo (limite sáb→dom) | DD07 | D2 |
| 3 | 1 | dataDevolucao | PROFESSOR, 22/11/2026 | 22/12/2026 | 23/12/2026 | retirada no domingo, resultado em dia útil | DD08 | D2 |
| 4 | 1 | dataDevolucao | VISITANTE, 23/11/2026 | 30/11/2026 | 03/12/2026 | resultado em dia útil, visitante | DD09 | D1 |
| 5 | 1 | dataDevolucao | VISITANTE, 21/11/2026 | 28/11/2026 | 01/12/2026 | resultado no sábado, visitante | DD10 | D1 |
| 6 | 1 | dataDevolucao | VISITANTE, 22/11/2026 | 30/11/2026 | 03/12/2026 | resultado no domingo, visitante | DD11 | D1 + D2 |
| 7 | 1 | dataDevolucao | VISITANTE, 27/12/2026 | 04/01/2027 | 07/01/2027 | domingo na virada do ano | DD12 | D1 + D2 |
| 8 | 1 | multaCentavos | ALUNO, 11 | 1200 | 1100 | limite: 1º dia a R$ 2,00 | MC05 | D3 |
| 9 | 1 | multaCentavos | ALUNO, 31 | 5000 | 5200 | limite: acima do teto | MC09 | D4 |
| 10 | 1 | multaCentavos | ALUNO, 100 | 5000 | 19000 | classe "acima do teto" | MC10 | D4 |
| 11 | 1 | multaCentavos | VISITANTE, 11 | 1200 | 1100 | limite: 1º dia a R$ 2,00 | MC12 | D3 |
| 12 | 1 | multaCentavos | VISITANTE, 31 | 5000 | 5200 | limite: acima do teto | MC13 | D4 |
| 13 | 1 | multaCentavos | PROFESSOR, 3 | 0 | 100 | limite: último dia de carência | MC15 | D5 |
| 14 | 1 | multaCentavos | PROFESSOR, 4 | 100 | 200 | limite: 1º dia cobrado | MC16 | D5 |
| 15 | 1 | multaCentavos | PROFESSOR, 13 | 1000 | 1100 | limite: 10º dia cobrado | MC17 | D5 |
| 16 | 1 | multaCentavos | PROFESSOR, 14 | 1200 | 1400 | limite: 11º dia cobrado | MC18 | D5 |
| 17 | 1 | multaCentavos | PROFESSOR, 33 | 5000 | 5200 | limite: atinge o teto | MC19 | D4 + D5 |
| 18 | 1 | multaCentavos | PROFESSOR, 34 | 5000 | 5400 | limite: acima do teto | MC20 | D4 + D5 |
| 19 | 1 | multaCentavos | ALUNO, −1 | exceção | nenhuma exceção | classe inválida: dias negativos | MC21 | D6 |
| 20 | 1 | multaCentavos | PROFESSOR, −1 | exceção | nenhuma exceção | classe inválida: dias negativos | MC22 | D6 |
| 21 | 1 | multaCentavos | VISITANTE, −1 | exceção | nenhuma exceção | classe inválida: dias negativos | MC23 | D6 |
| 22 | 1 | podeEmprestar | ALUNO, 3, 0, false | false | true | limite: ativos = limite (3) | PE03 | D7 |
| 23 | 1 | podeEmprestar | PROFESSOR, 8, 0, false | false | true | limite: ativos = limite (8) | PE05 | D7 |
| 24 | 1 | podeEmprestar | VISITANTE, 1, 0, false | false | true | limite: ativos = limite (1) | PE07 | D7 |
| 25 | 1 | podeEmprestar | ALUNO, 0, 1001, false | false | true | limite: multa 1 centavo acima de 1000 | PE09 | D7 |
| 26 | 1 | podeEmprestar | PROFESSOR, 0, 1001, false | false | true | classe "multa > 1000" | PE11 | D7 |
| 27 | 1 | podeEmprestar | ALUNO, 0, 0, true | false | true | classe "possui atraso" | PE12 | D7 |
| 28 | 1 | podeEmprestar | PROFESSOR, 0, 0, true | false | true | classe "possui atraso" | PE13 | D7 |
| 29 | 1 | podeEmprestar | VISITANTE, 0, 0, true | false | true | classe "possui atraso" | PE14 | D7 |
| 30 | 1 | podeEmprestar | ALUNO, 0, −1, false | exceção | nenhuma exceção | classe inválida: multa negativa | PE16 | D8 |
| 31 | 1 | podeRenovar | PROFESSOR, 3, false, false | false | true | limite: professor atingiu 3 renovações | PR06 | D9 |
| 32 | 1 | podeRenovar | VISITANTE, 0, false, false | false | true | classe "visitante nunca renova" | PR07 | D10 |
| 33 | 1 | multaTotalCentavos | ALUNO, {12} | 1400 | 0 | limite: lista com 1 elemento | MT02 | D11 |
| 34 | 1 | multaTotalCentavos | ALUNO, {5, 12, 0} | 1900 | 1400 | classe "vários elementos" | MT03 | D11 |
| 35 | 1 | multaTotalCentavos | ALUNO, {40, 1} | 5100 | 100 | classe "um empréstimo passa do teto" | MT04 | D11 |
| 36 | 1 | multaTotalCentavos | PROFESSOR, {3, 3} | 0 | 100 | carência do professor em cada empréstimo | MT06 | D11 + D5 |
| 37 | 1 | multaTotalCentavos | ALUNO, {30, 29} | 9800 | 4800 | limite: logo abaixo do teto total | MT07 | D11 |
| 38 | 1 | multaTotalCentavos | ALUNO, {30, 30} | 10000 | 5000 | limite: exatamente no teto total | MT08 | D11 |
| 39 | 1 | multaTotalCentavos | ALUNO, {30, 30, 1} | 10000 | 5100 | limite: logo acima do teto total | MT09 | D11 |
| 40 | 1 | multaTotalCentavos | ALUNO, {5, −1} | exceção | nenhuma exceção | classe inválida: elemento negativo | MT11 | D12 |
| 41 | 2 | multaCentavos | PROFESSOR, 8 | 500 | 600 | caminho C3 (1-2-3-4-6) | CB_MC3 | D5 |
| 42 | 2 | podeRenovar | PROFESSOR, 3, false, false | false | true | caminho C2 (1-3-4-6-7) | CB_PR2 | D9 |
| 43 | 2 | multaTotalCentavos | ALUNO, {5, 12} | 1900 | 1400 | caminho C3 (1-3-4-5-4-6-8-9) | CB_MT3 | D11 |
| 44 | 2 | multaTotalCentavos | ALUNO, {30, 30, 30, 30} | 10000 | 5000 | caminho C4 (1-3-4-5-4-6-7-8-9) | CB_MT4 | **D13** |

---

## Defeitos

| Defeito | Fase | Comportamento observado | Causa no código (confirmada na fase 2) | Falhas |
|---|---|---|---|---|
| D1 | 1 | `prazoDias(VISITANTE)` devolve 10 em vez de 7; toda data de visitante sai 3 dias depois | `default: return 10;` em `prazoDias` | 1, 4–7 |
| D2 | 1 | `dataDevolucao` não adia quando o resultado cai no domingo; adia quando a retirada é no domingo | testa `retirada.getDayOfWeek()` em vez do dia da `devolucao` | 2, 3, 6, 7 |
| D3 | 1 | O 11º dia cobrado sai a R$ 1,00 | `if (dias <= 11)` em vez de `<= 10` | 8, 11 |
| D4 | 1 | O teto de R$ 50,00 por empréstimo não é aplicado | não existe a linha do teto em `multaCentavos` | 9, 10, 12, 17, 18 |
| D5 | 1 | Carência do professor de 2 dias, não 3 | `diasAtraso - 2` em vez de `- 3` (a constante `CARENCIA_PROFESSOR_DIAS` nem é usada) | 13–18, 36, 41 |
| D6 | 1 | Dias negativos não lançam exceção | falta a verificação em `multaCentavos` | 19–21 |
| D7 | 1 | `podeEmprestar` devolve `true` com só uma condição válida | `<=` no limite (deveria ser `<`) e `\|\|` entre multa e atraso (deveria ser `&&`) | 22–29 |
| D8 | 1 | Multa negativa não lança exceção | só `emprestimosAtivos < 0` é verificado | 30 |
| D9 | 1 | Professor renova a 4ª vez | `maximo = 4` para professor (deveria ser 3) | 31, 42 |
| D10 | 1 | Visitante consegue renovar | o ternário dá `maximo = 2` para todo não-professor, inclusive visitante | 32 |
| D11 | 1 | `multaTotalCentavos` ignora o primeiro empréstimo | laço começa em `i = 1` (deveria ser `i = 0`) | 33–39, 43 |
| D12 | 1 | Elemento negativo não lança exceção | falta a verificação em `multaTotalCentavos` | 40 |
| **D13** | **2** | Quando o total passa de R$ 100,00, devolve 5000 em vez de 10000 | `total = TETO_MULTA_CENTAVOS` (constante errada; deveria ser `TETO_MULTA_TOTAL_CENTAVOS`) | 44 |

**Encontrado só lendo o código (sem falha observável nesta versão):** em `podeEmprestar`, a multa é comparada com `< TOLERANCIA_MULTA_CENTAVOS`, mas a especificação diz "no máximo R$ 10,00" (`<= 1000`). Nesta versão o `||` do D7 esconde o efeito. O teste PE08 (multa 1000 → true) revela esse defeito numa versão que tenha só ele.

### Observações

- Um defeito pode derrubar vários testes, e um teste pode falhar por dois defeitos ao mesmo tempo (ex.: falha 6 = D1 + D2). Por isso testamos cada regra **isolada**, com as outras entradas em valores seguros.
- Na fase 1, por causa do D11, não conseguimos chegar ao teto total de R$ 100,00. Na fase 2, o caminho C4 de `multaTotalCentavos` (`{30, 30, 30, 30}`) passou do teto e revelou o **D13**.
- Defeitos por omissão (D4, D6, D8, D12) não têm ramo no código, então a cobertura não os aponta: só a comparação com a especificação (caixa-preta) os encontra.
- Testes que **passaram** e mostram partes corretas do sistema: tipo nulo em todos os métodos, prazos de aluno e professor, todos os limites de empréstimo, limite de 2 renovações do aluno, reserva e atraso em `podeRenovar`, lista nula e lista vazia em `multaTotalCentavos`.
