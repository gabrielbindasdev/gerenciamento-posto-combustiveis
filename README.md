# ⛽ Sistema de Gerenciamento de Posto de Combustíveis

API REST desenvolvida em **Java e Spring Boot** para gerenciamento de um posto de combustíveis, permitindo cadastrar combustíveis, gerenciar bombas e registrar abastecimentos com cálculo automático dos valores.

O projeto foi desenvolvido com foco na aplicação prática de conceitos de **Programação Orientada a Objetos, desenvolvimento de APIs REST, persistência de dados e relacionamentos entre entidades**.

## 🚀 Tecnologias utilizadas

- ☕ Java
- 🌱 Spring Boot
- 🗄️ Spring Data JPA
- 🔄 Hibernate
- 🐬 MySQL
- 📦 Maven
- 🔧 API REST

## ⚙️ Funcionalidades

- Cadastro de combustíveis.
- Consulta de combustíveis.
- Cadastro de bombas de abastecimento.
- Consulta de bombas.
- Associação entre bombas e tipos de combustível.
- Registro de abastecimentos.
- Cálculo automático do valor total do abastecimento com base na quantidade de litros e no preço por litro.

## 🏗️ Estrutura do projeto

O sistema possui três entidades principais:

### TipoCombustivel

Responsável por armazenar os tipos de combustíveis disponíveis no posto, como gasolina e etanol.

### Bomba

Representa as bombas de abastecimento, associadas a um determinado tipo de combustível.

### Abastecimento

Armazena os registros de abastecimento, incluindo a bomba utilizada, quantidade de litros e valor total.

## 🔗 Relacionamentos entre entidades

- **Bomba → TipoCombustivel:** relacionamento `@ManyToOne`.
- **Abastecimento → Bomba:** relacionamento `@ManyToOne`.

Os relacionamentos são gerenciados pelo Hibernate por meio do JPA.

## 🧮 Exemplo de cálculo

O sistema realiza automaticamente o cálculo do valor total de cada abastecimento.

Exemplo:

| Descrição | Valor |
|---|---:|
| Combustível | Gasolina |
| Quantidade | 30 litros |
| Preço por litro | R$ 6,20 |
| **Valor total** | **R$ 186,00** |

Fórmula utilizada:

`Valor total = Quantidade de litros × Preço por litro`

## 🌎 Aplicação em Cenários Reais

O sistema foi desenvolvido pensando em necessidades reais de um posto de combustíveis, ajudando a organizar e controlar operações que fazem parte da rotina do estabelecimento.

Entre os problemas que a aplicação pode ajudar a resolver, estão:

- **Organização dos combustíveis:** permite manter um cadastro centralizado dos tipos de combustíveis comercializados pelo posto.
- **Controle das bombas:** facilita a identificação e o gerenciamento das bombas, associando cada uma ao seu respectivo tipo de combustível.
- **Registro de abastecimentos:** permite armazenar o histórico das operações realizadas, facilitando consultas e conferências posteriores.
- **Precisão nos cálculos:** automatiza o cálculo do valor de cada abastecimento, reduzindo erros de cálculo manual.
- **Controle financeiro:** fornece dados que podem ser utilizados para acompanhar o volume de abastecimentos e calcular o faturamento do estabelecimento.

### 💡 Benefícios para o negócio

A aplicação contribui para reduzir processos manuais, melhorar a organização das informações e facilitar o acompanhamento das operações do posto.

Em um cenário real, essas funcionalidades podem servir como base para um sistema mais completo de gestão, incorporando posteriormente controle de estoque, fluxo de caixa, relatórios financeiros e acompanhamento de vendas.

## 🛠️ Como executar o projeto

**1. Clone o repositório**

```bash
git clone https://github.com/gabrielbindasdev/gerenciamento-posto-combustiveis.git
```

**2. Abra o projeto na IDE**

Utilize IntelliJ IDEA ou outra IDE compatível com Java.

**3. Configure o banco de dados**

Crie um banco de dados MySQL e configure as credenciais no arquivo `application.yml` ou `application.properties`, conforme utilizado no projeto.

Exemplo de configuração:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/nome_do_banco
    username: seu_usuario
    password: sua_senha

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

**4. Execute a aplicação**

Execute a classe principal do Spring Boot ou utilize o Maven:

```bash
mvn spring-boot:run
```

## 🎯 Objetivo do projeto

Consolidar conhecimentos em desenvolvimento Back-end com Java e Spring Boot, trabalhando com:

- Criação de APIs REST.
- Organização em camadas.
- Mapeamento objeto-relacional (ORM).
- Relacionamentos entre entidades.
- Persistência de dados com MySQL.
- Regras de negócio.
- Cálculos automatizados.

---

⭐ Se este projeto foi útil ou interessante, considere deixar uma estrela no repositório!
