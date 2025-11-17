# Questão 4: Validação NF-e (Chain of Responsibility + CB + Rollback)

## Motivo da Escolha do Padrão

O **Chain of Responsibility** (Cadeia de Responsabilidade) é essencial para o sistema de validação, pois permite que o documento (`DocumentoNFe`) passe sequencialmente por múltiplos validadores especializados. Isso garante que a ordem das verificações seja respeitada (ex: não validar regras fiscais se o XML for inválido).

### Princípios SOLID Aplicados:

* **SRP (Single Responsibility Principle):** Cada validador (ex: `ValidadorSchemaXML`) tem a única responsabilidade de verificar um aspecto do documento.
* **OCP (Open/Closed Principle):** Adicionar um novo validador na cadeia é feito apenas ligando-o ao anterior, sem modificar o código dos validadores existentes.
* **DIP (Dependency Inversion Principle):** A `ValidationChain` depende do `ValidadorAbstrato`, não das classes concretas.

## Estrutura Principal e Recursos Avançados

* **ValidadorAbstrato (Handler):** Centraliza a lógica de **Timeout**, **Circuit Breaker** e **Validação Condicional**, delegando a lógica específica para os validadores concretos.
* **ContextoValidacao:** Objeto que carrega o documento, rastreia falhas e armazena a **lista de ações de Rollback** (`Runnable`).

### Resolução de Restrições Complexas:

1.  **Circuit Breaker (CB):** O `ContextoValidacao` rastreia falhas consecutivas. Ao atingir 3 falhas, o `ValidadorAbstrato` interrompe o processamento da cadeia, marcando os validadores seguintes como pulados.
2.  **Rollback:** O `ValidadorBancoDados` registra a ação de desfazimento (`Runnable`) no Contexto. Se a `ValidationChain` detectar falhas no final, ela executa todas as ações de Rollback na **ordem inversa** (LIFO), garantindo a consistência dos dados.
3.  **Validações Condicionais:** O `ValidadorAbstrato` usa a *flag* `requerSucessoAnterior` para pular validadores (como Regras Fiscais e SEFAZ) se houverem erros anteriores.
4.  **Timeout Individual:** Implementado no `ValidadorAbstrato` usando `ExecutorService` e `Future` para impor um limite de tempo a cada etapa.