# Questão 3: Controlador de Usina Nuclear (State Pattern)

## Motivo da Escolha do Padrão

O **State Pattern** (Padrão Estado) é a escolha ideal porque o **comportamento da usina muda drasticamente** dependendo do seu estado interno (ex: o que é uma falha no estado normal é uma transição para emergência no estado crítico). Ele elimina grandes estruturas de `if/else` ao encapsular cada comportamento e regra de transição em uma classe de estado separada.

### Princípios SOLID Aplicados:

* **SRP (Single Responsibility Principle):** Cada classe de estado (ex: `EstadoAlertaVermelho`) é responsável apenas por sua lógica de transição e comportamento.
* **OCP (Open/Closed Principle):** Adicionar um novo estado (ex: `EstadoTeste`) não requer modificação no `ControladorReator` (o Contexto).
* **LSP (Liskov Substitution Principle):** Todos os estados são intercambiáveis, respeitando o contrato `EstadoUsina`.

## Estrutura Principal e Regras Críticas

* **EstadoUsina:** Interface que define os métodos `entrar`, `sair`, `verificarCondicoes`.
* **ContextoUsina:** Objeto de dados que contém as condições da usina (temperatura, pressão, resfriamento).
* **ControladorReator (Contexto):** Mantém o estado atual, implementa as regras de **segurança global** e gerencia o `Modo Manutenção`.

### Resolução de Restrições Complexas:

1.  **Transição de EMERGENCIA:** O `ControladorReator` bloqueia a transição para `EMERGENCIA` se o reator não tiver passado antes por `ALERTA_VERMELHO`, garantindo o protocolo de segurança.
2.  **Regra de 30 Segundos:** O `EstadoAlertaAmarelo` inicia um cronômetro e só permite a transição para `ALERTA_VERMELHO` se a temperatura crítica persistir por mais de 30 segundos.
3.  **Modo Manutenção:** O `ControladorReator` salva o **estado anterior** na variável `estadoSuspenso` e o restaura ao sair da manutenção, garantindo a sobrescrita temporária sem perda de dados.

## Fluxo do Código

1.  O `Main.java` simula a mudança nas condições (`definirTemperatura`, `falharResfriamento`).
2.  O `ControladorReator` chama `verificarCondicoes()` no `EstadoUsina` atual.
3.  O Estado concreto avalia as regras de temperatura e decide a próxima transição chamando `reator.definirEstado(novoEstado)`.
4.  A transição só é realizada se passar pelas verificações de segurança globais do `ControladorReator`.