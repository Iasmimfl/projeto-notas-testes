# Projeto Notas - Testes Automatizados de Unidade

Atividade prática desenvolvida para a disciplina de **Engenharia de Software III (ADS.25)** do Curso Superior de Tecnologia em Análise e Desenvolvimento de Sistemas do **Instituto Federal do Piauí (IFPI) - Campus Corrente**, ministrada pelo **Prof. Dr. Misael Costa Júnior**.

## Autores

- **Iasmim Ferreira de Lima** ([@Iasmimfl](https://github.com/Iasmimfl))
- **Davi de Souza Santos Barbosa** ([@Davi07s](https://github.com/Davi07s))

## Visão Geral

O **Projeto Notas** consiste na ampliação de uma aplicação Java voltada para regras acadêmicas (`ResultadoAluno`), aplicando técnicas sistemáticas de projeto de testes de software e automação de testes de unidade com **JUnit 5** e análise de cobertura de código com **JaCoCo**.

Além de preservar a funcionalidade original de classificação básica (`classificar`), o projeto implementa e valida três novas funcionalidades:

1. `calcularMedia`: cálculo de média aritmética entre duas avaliações.
2. `classificarDesempenho`: categorização do desempenho por faixas de notas.
3. `verificarAprovacao`: avaliação combinada de média, frequência e entrega de atividades obrigatórias.

## Pré-requisitos

- **Java Development Kit (JDK) 17 ou superior**
    - Testado com Java 21.
- **Apache Maven 3.8 ou superior**
- **Git**

## Como Executar

### 1. Clonar o repositório

```bash
git clone https://github.com/Iasmimfl/projeto-notas-testes.git
cd projeto-notas-testes
```

### 2. Executar os testes

Para executar a suíte de testes automatizados e gerar o relatório de cobertura com o JaCoCo:

```bash
mvn clean verify
```

### 3. Visualizar o relatório de cobertura

Após a execução do Maven, o relatório do JaCoCo será gerado em:

```text
target/site/jacoco/index.html
```

No Windows PowerShell, o relatório pode ser aberto com:

```powershell
Start-Process .\target\site\jacoco\index.html
```

---

# Planejamento dos Casos de Teste

## Desafio 01: Cálculo da Média (`calcularMedia`)

### Regra

A função recebe duas notas válidas entre **0 e 10** e retorna a média aritmética simples.

| Caso | Nota 1 | Nota 2 | Resultado Esperado | Objetivo |
|---|---:|---:|---:|---|
| CT01 | 7,0 | 7,0 | 7,0 | Notas iguais |
| CT02 | 6,0 | 8,0 | 7,0 | Notas diferentes |
| CT03 | 7,5 | 8,0 | 7,75 | Notas decimais |
| CT04 | 0,0 | 10,0 | 5,0 | Extremos válidos do domínio |

---

## Desafio 02: Classificação de Desempenho (`classificarDesempenho`)

### Regras de faixa

| Faixa de média | Classificação |
|---|---|
| `0 <= média < 5` | Insuficiente |
| `5 <= média < 7` | Regular |
| `7 <= média < 9` | Bom |
| `9 <= média <= 10` | Excelente |

### Casos de teste

| Caso | Média | Resultado Esperado | Técnica Aplicada |
|---|---:|---|---|
| CT01 | 3,0 | Insuficiente | Particionamento de Equivalência |
| CT02 | 6,0 | Regular | Particionamento de Equivalência |
| CT03 | 8,0 | Bom | Particionamento de Equivalência |
| CT04 | 9,5 | Excelente | Particionamento de Equivalência |
| CT05 | 4,9 | Insuficiente | Análise de Valor Limite |
| CT06 | 5,0 | Regular | Análise de Valor Limite |
| CT07 | 6,9 | Regular | Análise de Valor Limite |
| CT08 | 7,0 | Bom | Análise de Valor Limite |
| CT09 | 8,9 | Bom | Análise de Valor Limite |
| CT10 | 9,0 | Excelente | Análise de Valor Limite |

---

## Desafio 03: Aprovação Acadêmica (`verificarAprovacao`)

### Regra

O aluno é considerado aprovado (`true`) somente quando **todas** as condições abaixo forem atendidas:

- Média maior ou igual a **7,0**;
- Frequência maior ou igual a **75%**;
- Atividades obrigatórias entregues (`true`).

### Tabela de decisão

| Regra | Média >= 7,0 | Frequência >= 75% | Atividades Entregues | Entradas Utilizadas | Retorno Esperado |
|---|---|---|---|---|---|
| R1 | V | V | V | `(8,0, 80,0, true)` | `true` |
| R2 | V | V | F | `(8,0, 80,0, false)` | `false` |
| R3 | V | F | V | `(8,0, 70,0, true)` | `false` |
| R4 | V | F | F | `(8,0, 70,0, false)` | `false` |
| R5 | F | V | V | `(6,0, 80,0, true)` | `false` |
| R6 | F | V | F | `(6,0, 80,0, false)` | `false` |
| R7 | F | F | V | `(6,0, 70,0, true)` | `false` |
| R8 | F | F | F | `(6,0, 70,0, false)` | `false` |

**Legenda:**

- `V` = Verdadeiro
- `F` = Falso

---

# Evidências de Execução e Cobertura

Após a execução da suíte de testes, foram obtidas as seguintes evidências:

- **Total de testes executados:** 22
- **Falhas:** 0
- **Erros:** 0
- **Cobertura de instruções (JaCoCo):** 100% (51 de 51 instruções)
- **Cobertura de ramos (JaCoCo):** 100% (14 de 14 ramos)

## Evidência da Execução

Caso o print do terminal seja salvo na pasta `docs/` com o nome `evidencia2.png`, ele pode ser adicionado ao README da seguinte forma:

![Execução Maven](docs/evidencia2.png)

## Relatório JaCoCo

O relatório de cobertura pode ser encontrado após a execução do Maven em:

```text
target/site/jacoco/index.html
```

---

# Tecnologias Utilizadas

- Java
- JUnit 5
- Maven
- JaCoCo
- Git
- GitHub