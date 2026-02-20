🧾 Order Management System

Sistema de gerenciamento de pedidos desenvolvido em Java com foco em Programação Orientada a Objetos (POO), modelagem de domínio e organização de código.

<p align="center"> Projeto acadêmico voltado para prática real de conceitos fundamentais de desenvolvimento orientado a objetos. </p>
🚀 Demonstração

O sistema roda via console e permite:

Cadastro de cliente

Criação de pedido

Adição de múltiplos produtos

Definição de status do pedido

Cálculo automático do valor total

Impressão de resumo completo da ordem

🧠 Conceitos Aplicados

Programação Orientada a Objetos

Encapsulamento

Associação entre classes

Composição

Delegação de responsabilidades

Modularização em pacotes

Uso de Enums

Sobrescrita de toString()

ArrayList

LocalDate e LocalDateTime

StringBuilder

🏗️ Estrutura do Projeto
src
│
├── application
│   └── Program.java
│
├── entities
│   ├── Cliente.java
│   ├── Ordem.java
│   ├── ItemOrdem.java
│   └── Produto.java
│
└── entities/enums
    └── StatusOrdem.java
🧩 Modelagem
Cliente

Armazena:

Nome

Email

Data de nascimento

Produto

Representa um produto contendo:

Nome

Preço

ItemOrdem

Item pertencente a um pedido:

Produto

Quantidade

Subtotal calculado

Ordem

Classe central do sistema:

Responsável por:

Gerenciar itens

Calcular total

Gerar resumo do pedido

Contém:

Data do pedido

Status

Cliente

Lista de itens

StatusOrdem (Enum)

Controle de estado do pedido:

PENDING_PAYMENT
PROCESSING
SHIPPED
DELIVERED
▶️ Como Executar
1️⃣ Clonar repositório
git clone https://github.com/seu-usuario/seu-repositorio.git
2️⃣ Abrir na IDE

Pode ser executado em:

IntelliJ

Eclipse

VS Code

3️⃣ Executar

Rodar a classe:

Program.java
💻 Exemplo de Execução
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
Saída:
ORDER SUMMARY:
Order moment: 20/02/2026 14:35:12
Order status: PROCESSING
Client: Maria Silva (15/04/1995) - maria@gmail.com

Order items:
TV, $1200.00, Quantity: 1, Subtotal: $1200.00
Mouse, $50.00, Quantity: 2, Subtotal: $100.00

Total price: $1300.00
🎯 Objetivo

O projeto foi desenvolvido para praticar:

Modelagem orientada a objetos

Separação de responsabilidades

Organização em camadas

Construção de um pequeno domínio de negócio

Mais do que apenas funcionar, a proposta foi estruturar o código como um sistema real.

🔮 Melhorias Futuras

Validação de entrada de dados

Tratamento de exceções

Persistência em arquivo ou banco de dados

Interface gráfica

API REST com Spring Boot

Testes unitários (JUnit)

👨‍💻 Autor

Pedro Augusto Ribeiro Ferreira

Estudante de programação focado em Java e desenvolvimento backend.

⭐ Contribuição

Sugestões e feedbacks são muito bem-vindos!
Se você gostou do projeto, considere dar uma ⭐ no repositório.
