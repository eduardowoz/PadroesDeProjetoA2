# Questão 1: Sistema de Análise de Risco (Strategy Pattern)

## Motivo da Escolha do Padrão

O **Strategy Pattern** (Padrão Estratégia) é o mais adequado porque o problema exige que os **algoritmos de cálculo de risco** sejam **intercambiáveis em tempo de execução** e que o código cliente (`SistemaAnaliseRisco`) não dependa dos detalhes de cada algoritmo.

### Princípios SOLID Aplicados:

* **SRP (Single Responsibility Principle):** Cada classe de estratégia tem a única responsabilidade de implementar um algoritmo de cálculo específico.
* **OCP (Open/Closed Principle):** O sistema está **aberto à extensão** (adicionar novos algoritmos de risco), mas **fechado à modificação** (não é necessário alterar o orquestrador para incluir um novo cálculo).
* **DIP (Dependency Inversion Principle):** O orquestrador depende da **abstração** (`EstrategiaRisco`), e não das classes concretas.

## Estrutura Principal

* **EstrategiaRisco:** Interface que define o contrato (`calcularRisco`).
* **ContextoFinanceiro:** Objeto que carrega os múltiplos parâmetros financeiros complexos.
* **SistemaAnaliseRisco (Contexto):** Classe orquestradora que contém a referência para a estratégia e expõe o método `analisar()`.
* **Estratégias Concretas:** Classes que implementam o cálculo específico (VaR, ES, Stress Testing).

## Fluxo do Código

1.  O `Main.java` cria o **ContextoFinanceiro** (os parâmetros de entrada).
2.  Instancia o **SistemaAnaliseRisco** com esse contexto.
3.  Usa o método `definirEstrategia()` para **trocar o algoritmo dinamicamente**.
4.  Chama `analisar()` no Sistema. O Contexto delega a execução do método `calcularRisco()` à estratégia atualmente configurada.
5.  **Resultado:** O cliente muda de algoritmo sem precisar saber como cada um é implementado internamente.