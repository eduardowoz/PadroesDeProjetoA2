# Questão 2: Integração com Legado Bancário (Adapter Pattern)

## Motivo da Escolha do Padrão

O **Adapter Pattern** (Padrão Adaptador) é ideal para esta questão, pois permite a **integração entre interfaces incompatíveis** (`ProcessadorTransacoes` e `SistemaBancarioLegado`) sem a necessidade de modificar o código moderno ou o sistema legado existente.

### Princípios SOLID Aplicados:

* **SRP (Single Responsibility Principle):** O `AdaptadorTransacoes` tem a única responsabilidade de traduzir chamadas; ele não processa nem armazena dados.
* **OCP (Open/Closed Principle):** Se um novo sistema legado surgir, basta criar um novo adaptador (aberto à extensão), sem modificar o código do cliente moderno (fechado à modificação).
* **DIP (Dependency Inversion Principle):** O cliente moderno depende apenas da abstração (`ProcessadorTransacoes`).

## Estrutura Principal

* **Interface Alvo (`ProcessadorTransacoes`):** A interface moderna que o cliente utiliza.
* **Adaptador (`AdaptadorTransacoes`):** Implementa a Interface Alvo e usa a classe legada, fazendo as conversões.
* **Classe Adaptada (`SistemaBancarioLegado`):** A classe existente com a interface incompatível.
* **Conversão Bidirecional:** O Adaptador traduz a requisição **Moderno → Legado** e a resposta **Legado → Moderno**.

## Fluxo do Código

1.  O cliente chama o método `autorizar()` na interface `ProcessadorTransacoes` (que é implementada pelo Adaptador).
2.  O Adaptador faz a conversão de **tipos de dados** (String moeda $\to$ int código) e **adiciona o campo obrigatório** (`id_estabelecimento`).
3.  O Adaptador chama o método `processarTransacao()` do sistema legado.
4.  A resposta do legado é convertida pelo Adaptador (int status $\to$ boolean sucesso) para a `RespostaTransacao` moderna.
5.  O cliente recebe a resposta limpa e formatada, sem conhecer os detalhes do `HashMap` ou dos códigos de moeda.