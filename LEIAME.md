# Projeto de Teste de Software — Biblioteca

Trabalho de Engenharia de Software. Testamos um sistema de biblioteca em Java que contém defeitos, em três fases: caixa-preta, caixa-branca e TDD.

## Fases

| Fase | Técnica | Prazo | Situação |
|---|---|---|---|
| 1 | Caixa-preta: partição de equivalência e valor-limite | 24/11/2026 | Entregue |
| 2 | Caixa-branca: cobertura e complexidade ciclomática | 30/11/2026 | Entregue |
| 3 | TDD: classe `FilaReservas` | 30/11/2026 | Entregue |

## Estrutura do repositório

```
src/main/java/br/edu/biblioteca   RegrasBiblioteca e TipoUsuario (sistema sob teste) e FilaReservas (fase 3)
src/test/java/br/edu/biblioteca   Testes JUnit 5
img/                              Grafos de fluxo de controle da fase 2
PLANO-DE-TESTES.md                Fase 1: classes de equivalência, valores-limite e testes
DEFEITOS.md                       Falhas e defeitos encontrados, com a fase de cada um
CAIXA-BRANCA.md                   Fase 2: cobertura, grafos, V(G) e caminhos-base
USO-DE-IA.md                      Como usamos IA em cada fase
pom.xml                           Maven, com JUnit 5 e JaCoCo
```

## Testes

| Fase | Arquivos | Casos |
|---|---|---|
| 1 | `PrazoDiasTest`, `LimiteEmprestimosTest`, `DataDevolucaoTest`, `MultaCentavosTest`, `PodeEmprestarTest`, `PodeRenovarTest`, `MultaTotalCentavosTest`, `ExemploTest` | 92 |
| 2 | `CaminhosMultaCentavosTest`, `CaminhosPodeRenovarTest`, `CaminhosMultaTotalCentavosTest`, `CoberturaRamosPodeEmprestarTest` | 12 |
| 3 | `FilaReservasTest` | 10 |

## Como rodar

Requer **JDK 17 ou superior**.

```
mvn test
```

- Resultado esperado: **114 testes, 44 falhas**. As falhas são os defeitos de `RegrasBiblioteca`: o esperado de cada teste vem da especificação (Anexo A), e o `pom.xml` não interrompe o build quando um teste falha. Todos os testes da `FilaReservas` passam.
- Relatório de cobertura: `target/site/jacoco/index.html`.

## Equipe

- Ana Luiza
- Ana Vírna
- Maria Fernanda
- Pedro Paulo
