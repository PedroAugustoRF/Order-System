Boa — então vamos deixar **nível GitHub de verdade (padrão projeto open-source)**.
Esse abaixo já está estruturado como README profissional: capa, sumário clicável, seções bem separadas e leitura fluida.

> 👉 **Só copiar tudo e colar no `README.md`** (apague o antigo inteiro).

---

# 🧾 Order Management System

<p align="center">
  <b>Sistema de gerenciamento de pedidos em Java</b><br>
  Aplicação de console desenvolvida para prática real de <b>Programação Orientada a Objetos</b>.
</p>

---

## 📌 Sobre o Projeto

O **Order Management System** é uma aplicação Java executada via terminal que simula o fluxo básico de um sistema de pedidos.

O usuário cadastra um cliente, cria um pedido, adiciona produtos e o sistema calcula automaticamente os subtotais e o valor total da ordem, exibindo um resumo formatado ao final.

O foco do projeto **não foi apenas fazer funcionar**, mas estruturar corretamente um domínio de negócio utilizando princípios de POO.

---

## 🎯 Objetivo

Praticar conceitos fundamentais que aparecem em sistemas reais:

* modelagem de domínio
* responsabilidade de classes
* organização em camadas
* legibilidade de código
* reutilização

---

## 🧠 Conceitos de POO Aplicados

| Conceito       | Onde aparece no projeto                       |
| -------------- | --------------------------------------------- |
| Encapsulamento | Atributos privados + getters/setters          |
| Composição     | `Ordem` contém `ItemOrdem`                    |
| Associação     | `ItemOrdem` → `Produto` / `Ordem` → `Cliente` |
| Enum           | Controle de estado do pedido                  |
| Delegação      | `Ordem` calcula total usando os itens         |
| Sobrescrita    | `toString()` personalizado                    |
| Modularização  | Separação em pacotes                          |

---

## 🏗️ Estrutura do Projeto

```
src/
│
├── application/
│   └── Program.java        -> Entrada do sistema
│
├── entities/
│   ├── Cliente.java        -> Dados do cliente
│   ├── Produto.java        -> Produto do catálogo
│   ├── ItemOrdem.java      -> Item pertencente ao pedido
│   └── Ordem.java          -> Regra de negócio principal
│
└── entities/enums/
    └── StatusOrdem.java    -> Estados do pedido
```

---

## 🧩 Modelo de Domínio

**Cliente**

* Nome
* Email
* Data de nascimento

**Produto**

* Nome
* Preço

**ItemOrdem**

* Produto
* Quantidade
* Subtotal

**Ordem**

* Momento do pedido
* Status
* Cliente
* Lista de itens
* Cálculo do total

**StatusOrdem (Enum)**

```
PENDING_PAYMENT
PROCESSING
SHIPPED
DELIVERED
```

O uso de `Enum` evita erros de estado e padroniza o fluxo do sistema.

---

## ▶️ Como Executar

### 1. Clonar o repositório

```bash
git clone https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git
```

### 2. Abrir o projeto

Abra em qualquer IDE Java:

* IntelliJ IDEA
* Eclipse
* VS Code

### 3. Executar

Rodar o arquivo:

```
src/application/Program.java
```

---

## 💻 Funcionamento

O sistema solicitará no terminal:

```
Dados do cliente
Status do pedido
Quantidade de itens
Dados de cada produto
```

Após a entrada de dados, será exibido o resumo completo.

---

## 📄 Exemplo de Saída

```
ORDER SUMMARY:
Order moment: 20/02/2026 14:35:12
Order status: PROCESSING
Client: Maria Silva (15/04/1995) - maria@gmail.com

Order items:
TV, $1200.00, Quantity: 1, Subtotal: $1200.00
Mouse, $50.00, Quantity: 2, Subtotal: $100.00

Total price: $1300.00
```

---

## 📈 O que este projeto demonstra

Este projeto mostra capacidade de:

* estruturar código
* entender relações entre objetos
* modelar um pequeno domínio
* organizar pacotes corretamente
* escrever código legível

Não é apenas um exercício de sintaxe, mas um exercício de **arquitetura básica de software**.

---

## 🔮 Melhorias Futuras

* Validação de dados do usuário
* Tratamento de exceções
* Persistência em arquivo
* Banco de dados
* Interface gráfica
* API REST com Spring Boot
* Testes unitários com JUnit

---

## 👨‍💻 Autor

**Pedro Augusto Ribeiro Ferreira**
Estudante de programação | Java & Backend

---

## ⭐ Feedback

Sugestões e críticas são bem-vindas!
Se o projeto te ajudou de alguma forma, considere dar uma estrela no repositório.

---
