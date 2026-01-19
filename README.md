# 🏦 Sistema Integrado: Gestão Bancária & Comercial (POO)

Este repositório contém um sistema desenvolvido em **Java** que integra um módulo bancário completo a uma plataforma de gestão de loja e estoque. O projeto foi estruturado utilizando conceitos sólidos de **Programação Orientada a Objetos (POO)**.

---

## 🚀 Funcionalidades Principais

### 💳 Módulo Bancário
* **Gestão de Contas:** Criação de contas bancárias com geração automática de numeração sequencial.
* **Operações Financeiras:** Realização de saques, depósitos e transferências entre contas.
* **Segurança:** Sistema de autenticação por senha para o Gerente realizar operações administrativas.
* **Histórico:** Registro detalhado de transações para consulta do titular.

### 🛍️ Módulo de Loja (Varejo)
* **Gestão de Inventário:** Cadastro, edição e exclusão de produtos com controle de estoque.
* **Vendas Integradas:** Processamento de vendas onde o débito é realizado automaticamente na conta bancária do cliente.
* **Compra de Fornecedores:** Entrada de novos produtos com atualização automática de estoque e saldo de caixa.
* **Histórico de Vendas:** Registro completo de todas as vendas realizadas para acompanhamento administrativo.

---

## ⚖️ Regras de Negócio Implementadas

Para garantir a integridade do sistema, foram aplicadas as seguintes regras:
* **Margem de Lucro:** Todo produto adquirido de fornecedores recebe automaticamente um acréscimo de **30%** sobre o preço de custo para definir o preço de venda.
* **Bloqueio de Segurança:** A loja é automaticamente **bloqueada** se o caixa permanecer zerado após 3 operações consecutivas.
* **Validação de Saldo:** O sistema utiliza exceções personalizadas para impedir saques ou compras caso o saldo da conta seja insuficiente.
* **Status da Loja:** Se a loja não possuir saldo para uma compra de fornecedor (e não for a primeira compra), seu status muda para **Pendente**.

---

## 🛠️ Tecnologias e Conceitos de POO
* **Encapsulamento:** Uso de atributos privados com métodos Getters e Setters para proteção de dados.
* **Coleções (Collections):** Uso de `ArrayList` para gerenciar contas e `HashMap` para organizar itens de compra.
* **Tratamento de Exceções:** Implementação de `try-catch` para lidar com erros de valores inválidos e saldo insuficiente.
* **Enumerações:** Uso de `Enum` para categorizar produtos e estados da loja.
* **Interface Gráfica:** Utilização da biblioteca `javax.swing.JOptionPane` para interação com o usuário através de caixas de diálogo.

---

## 📂 Como Executar
1. Clone este repositório.
2. Certifique-se de que possui o **JDK** instalado (versão 11 ou superior recomendada).
3. Compile os arquivos `.java` dentro do pacote `POO`.
4. Execute a classe `Main.java` para iniciar o sistema integrado ou `Banco.java` para testar apenas o módulo financeiro.

---
**Desenvolvido por:** Paulo Henrique
