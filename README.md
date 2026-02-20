📦 Order Management System (Java OOP Project)

Sistema de gerenciamento de pedidos desenvolvido em Java com foco na aplicação prática de Programação Orientada a Objetos (POO), modelagem de domínio e organização em camadas.

📖 Sobre o Projeto

Este projeto simula um sistema simples de pedidos via console, permitindo:

Cadastro de cliente

Criação de pedido

Definição de status do pedido

Adição de múltiplos produtos

Cálculo automático do valor total

Geração de resumo completo da ordem

O objetivo principal foi aplicar corretamente conceitos fundamentais de POO, priorizando organização, responsabilidade das classes e clareza na modelagem.

🧠 Conceitos Aplicados

✔ Programação Orientada a Objetos

✔ Encapsulamento

✔ Composição

✔ Associação entre classes

✔ Delegação de responsabilidades

✔ Enum para controle de estado

✔ Modularização em pacotes

✔ Uso de ArrayList

✔ Manipulação de datas com LocalDate e LocalDateTime

✔ Sobrescrita do método toString()

✔ Uso de StringBuilder para construção de saída formatada

🏗️ Estrutura do Projeto
src/
│
├── application/
│   └── Program.java
│
├── entities/
│   ├── Cliente.java
│   ├── Ordem.java
│   ├── ItemOrdem.java
│   └── Produto.java
│
└── entities/enums/
    └── StatusOrdem.java
🧩 Modelagem das Classes
🔹 Cliente

Responsável por armazenar:

Nome

Email

Data de nascimento

🔹 Produto

Representa o produto com:

Nome

Preço

🔹 ItemOrdem

Representa um item dentro do pedido:

Quantidade

Preço

Produto associado

Contém método para cálculo do subtotal.

🔹 Ordem

Classe principal do domínio:

Data do pedido

Status (Enum)

Cliente

Lista de itens

Responsável por:

Adicionar/remover itens

Calcular valor total

Gerar resumo completo da ordem

🔹 StatusOrdem (Enum)

Controla o estado do pedido:

PENDING_PAYMENT

PROCESSING

SHIPPED

DELIVERED

Uso de Enum garante maior segurança e padronização do estado do sistema.

▶️ Como Executar

Clone o repositório:

git clone https://github.com/seu-usuario/seu-repositorio.git

Abra o projeto em sua IDE (Eclipse, IntelliJ, VS Code etc.)

Execute a classe:

Program.java

Siga as instruções no console.

📌 Exemplo de Execução
Enter client data:
Name: Maria Silva
Email: maria@gmail.com
Birth date (DD/MM/YYYY): 15/04/1995

Enter order status: PROCESSING

How many items to this order? 2

Enter product data:
Product name: TV
Product price: 1200.00
Quantity: 1

Enter product data:
Product name: Mouse
Product price: 50.00
Quantity: 2

Saída final:

ORDER SUMMARY:
Order moment: 20/02/2026 14:35:12
Order status: PROCESSING
Client: Maria Silva (15/04/1995) - maria@gmail.com

Order items:
TV, $1200.00, Quantity: 1, Subtotal: $1200.00
Mouse, $50.00, Quantity: 2, Subtotal: $100.00

Total price: $1300.00
🎯 Objetivo do Projeto

Este projeto foi desenvolvido como prática de:

Modelagem orientada a objetos

Organização em pacotes

Separação de responsabilidades

Construção de um mini domínio de negócio real

A ideia não foi apenas "fazer funcionar", mas estruturar o código como um sistema profissional.

🚀 Possíveis Melhorias Futuras

Validação de entrada de dados

Tratamento de exceções

Persistência em arquivo ou banco de dados

Interface gráfica

Versão com Spring Boot (API REST)

Testes unitários com JUnit

👨‍💻 Autor

Pedro Augusto Ribeiro Ferreira
Estudante de programação focado em Java e desenvolvimento orientado a objetos.
