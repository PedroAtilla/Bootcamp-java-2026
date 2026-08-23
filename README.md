# Bootcamp-java-2026
Desafio feito com base nos estudos e focado em padrões de projeto
# Padrões de Projeto na Prática: Implementação do Padrão Strategy com Java Puro

Este repositório foi desenvolvido como entrega para o Desafio de Projeto sobre **Design Patterns (Padrões de Projeto)** do Bootcamp de Java. 

Seguindo a flexibilidade oferecida na descrição do desafio, o foco deste projeto foi isolar e aprofundar o entendimento prático em um padrão específico do catálogo clássico do GoF (*Gang of Four*): o **Strategy**.

## 🎯 Objetivo do Projeto
O objetivo principal é demonstrar como o padrão comportamental **Strategy** resolve problemas de elegância, legibilidade e manutenção de código. 

O sistema simula um calculador de impostos interestaduais dinâmico. Em vez de utilizar estruturas inchadas e complexas de `if/else` ou `switch-case` dentro da regra de negócio principal, a lógica de cálculo de cada estado foi isolada em sua própria classe. Isso torna o sistema totalmente modular e alinhado aos princípios do **Clean Code** e do **SOLID** (especificamente o princípio Aberto/Fechado).

## 🛠️ Tecnologias Utilizadas
* **Java 21** (Sintaxe pura e nativa)
* **VS Code** (Ambiente de desenvolvimento)

## 🎮 Como Funciona o Sistema Interativo
Ao executar a classe `Main.java` no terminal, o programa interage diretamente com o usuário através da classe `Scanner`:
1. Solicita que o usuário digite o valor bruto da venda.
2. Exibe as opções de estados cadastrados (**SP, RJ, CE, MG**).
3. Solicita a sigla do estado de destino.
4. O contexto (`GeradorNotaFiscal`) recebe dinamicamente a estratégia correta e realiza o cálculo, exibindo o imposto isolado e o valor total formatado.

## 📁 Estrutura de Classes Implementada
* **`CalculoImposto` (Interface):** O contrato geral que define a assinatura do algoritmo de cálculo.
* **`ImpostoSaoPaulo`, `ImpostoRioJaneiro`, `ImpostoCeara`, `ImpostoMinasGerais` (Classes Concretas):** As estratégias específicas contendo as diferentes alíquotas de imposto.
* **`GeradorNotaFiscal` (Contexto):** A classe que mantém a referência para a estratégia atual e executa o cálculo sem saber os detalhes internos de cada imposto.
* **`Main` (Classe Principal):** Gerencia o fluxo de entrada de dados do terminal e injeta a estratégia escolhida pelo usuário no contexto.
