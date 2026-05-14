# FIAP Bank ATM - Checkpoint 2

Projeto desenvolvido para a disciplina **Domain Driven Design - Java**, com o objetivo de evoluir o sistema **FIAP Bank ATM** da versão Alpha para a versão Beta, aplicando conceitos de Orientação a Objetos, Domain-Driven Design, separação de camadas, encapsulamento, herança, polimorfismo, Template Method, Factory, Singleton e histórico de movimentações.

---

## Objetivo do Projeto

O objetivo deste checkpoint é refatorar o caixa eletrônico do FIAP Bank, removendo a estrutura procedural e organizando o sistema em uma arquitetura orientada a objetos.

A aplicação mantém as funcionalidades principais de autenticação e operações bancárias, agora com uma estrutura mais profissional e com registro detalhado de movimentações.

---

## Funcionalidades Implementadas

- Autenticação por senha
- Bloqueio após tentativas inválidas de acesso
- Consulta de saldo
- Depósito
- Saque
- Cobrança de taxa em conta corrente
- Histórico de movimentações
- Registro de data e hora das operações
- Controle de saldo insuficiente
- Separação em camadas
- Uso de classes de domínio e Value Objects
- Uso de `BigDecimal` para valores monetários
- Uso de `List` para armazenar movimentações
- Uso de `LocalDateTime` para registrar data e hora
- Implementação de Factory
- Implementação de Singleton
- Implementação de Template Method

---

## Estrutura do Projeto

```text
fiap-ddd-java-checkpoint2-atm/
 └── src/
     └── br/
         └── fiap/
             └── bank/
                 └── atm/
                     ├── application/
                     │   ├── Main.java
                     │   ├── ContaService.java
                     │   ├── AutorizacaoService.java
                     │   └── ContaFactory.java
                     │
                     ├── model/
                     │   ├── BaseEntity.java
                     │   ├── Cliente.java
                     │   ├── ContaAcesso.java
                     │   ├── Dinheiro.java
                     │   ├── Movimentacao.java
                     │   ├── TipoMovimentacao.java
                     │   ├── StatusConta.java
                     │   ├── Conta.java
                     │   ├── ContaCorrente.java
                     │   └── ContaPoupanca.java
                     │
                     ├── presentation/
                     │   └── TerminalBancarioController.java
                     │
                     └── infrastructure/
                         └── ContaRepository.java
```

---

## Camadas da Aplicação

### `presentation`

Camada responsável pela interação com o usuário.

Contém o menu do caixa eletrônico, leitura de dados pelo teclado e exibição das mensagens no console.

Classe principal da camada:

```text
TerminalBancarioController
```

---

### `application`

Camada responsável pela orquestração do sistema.

Ela conecta a camada de apresentação com a camada de domínio, sem conter regras financeiras diretamente.

Classes da camada:

```text
Main
ContaService
AutorizacaoService
ContaFactory
```

---

### `model`

Camada de domínio da aplicação.

Contém as entidades, Value Objects, regras de negócio, abstrações e comportamentos principais do sistema.

Classes da camada:

```text
BaseEntity
Cliente
ContaAcesso
Dinheiro
Movimentacao
Conta
ContaCorrente
ContaPoupanca
TipoMovimentacao
StatusConta
```

---

### `infrastructure`

Camada responsável por simular o armazenamento de dados em memória.

Classe da camada:

```text
ContaRepository
```

---

## Classe Principal

A classe principal do projeto é:

```text
br.fiap.bank.atm.application.Main
```

Ela inicializa o sistema, cria o cliente, cria a conta, instancia os serviços e chama o terminal bancário.

---

## Dados Padrão para Teste

O sistema inicia com os seguintes dados:

```text
Cliente: João Pedro Ribeiro Palermo
Senha: 1234
Tipo de conta: Conta Corrente
Saldo inicial: R$ 0,00
Taxa de saque da Conta Corrente: R$ 2,50
```

---

## Menu do Sistema

Ao executar o projeto, o sistema exibe o seguinte menu:

```text
[1] Consultar Saldo
[2] Fazer Depósito
[3] Fazer Saque
[4] Histórico de Movimentações
[5] Sair
```

---

## Regras de Negócio

### Autenticação

O cliente deve informar a senha correta para acessar o sistema.

Caso erre a senha repetidas vezes, a conta de acesso é bloqueada.

---

### Depósito

O depósito só é realizado quando o valor informado é maior que zero.

Quando o depósito é feito com sucesso, o saldo é atualizado e uma movimentação do tipo `DEPOSITO` é registrada no histórico.

---

### Saque

O saque só é realizado quando:

- a conta está ativa;
- o valor informado é maior que zero;
- existe saldo suficiente para o saque e para a taxa, quando houver.

Na Conta Corrente, além do valor do saque, é cobrada uma taxa de R$ 2,50.

Quando o saque é feito com sucesso, o sistema registra uma movimentação do tipo `SAQUE`.

Quando a taxa é cobrada, o sistema registra uma movimentação separada do tipo `TAXA`.

---

### Histórico de Movimentações

O histórico registra as operações realizadas com sucesso.

Cada movimentação possui:

```text
Data e hora
Tipo da movimentação
Valor da movimentação
```

Tipos possíveis de movimentação:

```text
DEPOSITO
SAQUE
TAXA
RENDIMENTO
```

---

## Exemplo de Execução

### Teste 1: tentativa de saque com saldo zero

Entrada:

```text
Senha: 1234
Opção: 3
Valor do saque: 10
```

Resultado esperado:

```text
Erro ao realizar saque: Saldo insuficiente para realizar a operação.
```

Histórico esperado:

```text
Nenhuma movimentação registrada até o momento.
```

---

### Teste 2: depósito

Entrada:

```text
Opção: 2
Valor do depósito: 100
```

Resultado esperado:

```text
Depósito realizado com sucesso.
Novo saldo: R$ 100,00
```

Histórico esperado:

```text
DEPOSITO - R$ 100,00
```

---

### Teste 3: saque em Conta Corrente

Entrada:

```text
Opção: 3
Valor do saque: 50
```

Resultado esperado:

```text
Saque realizado com sucesso.
Novo saldo: R$ 47,50
```

Histórico esperado:

```text
DEPOSITO - R$ 100,00
SAQUE - R$ 50,00
TAXA - R$ 2,50
```

---

## Como Executar

### Pelo IntelliJ IDEA, Eclipse ou VS Code

1. Abra o projeto na IDE.
2. Verifique se a pasta `src` está marcada como pasta de código-fonte.
3. Execute a classe:

```text
br.fiap.bank.atm.application.Main
```

---

### Pelo Terminal

Acesse a pasta raiz do projeto e compile os arquivos:

```bash
javac -d out src/br/fiap/bank/atm/application/*.java src/br/fiap/bank/atm/model/*.java src/br/fiap/bank/atm/presentation/*.java src/br/fiap/bank/atm/infrastructure/*.java
```

Depois execute:

```bash
java -cp out br.fiap.bank.atm.application.Main
```

---

## Conceitos Aplicados

### Encapsulamento

Os atributos das classes foram definidos como privados ou protegidos, evitando alteração direta dos dados.

O acesso aos dados ocorre por métodos controlados.

---

### Value Objects

Foram criadas classes para representar conceitos importantes do domínio, como:

```text
Dinheiro
ContaAcesso
Movimentacao
```

---

### Herança

A classe abstrata `Conta` representa o comportamento comum das contas bancárias.

As classes `ContaCorrente` e `ContaPoupanca` herdam de `Conta`.

---

### Polimorfismo

As contas podem executar comportamentos diferentes a partir da mesma abstração `Conta`.

Exemplo:

```java
Conta conta = new ContaCorrente(...);
```

---

### Template Method

O método de saque segue um fluxo definido na classe abstrata `Conta`.

A regra específica de taxa é aplicada pelas subclasses.

Fluxo do saque:

```text
Validar conta
Validar valor
Validar saldo
Debitar valor
Registrar saque
Aplicar regra de taxa específica
```

---

### Factory

A classe `ContaFactory` centraliza a criação dos objetos de conta.

Ela permite criar:

```text
ContaCorrente
ContaPoupanca
```

---

### Singleton

As classes `ContaFactory` e `ContaRepository` utilizam Singleton para garantir uma única instância em memória.

---

## Observações Técnicas

- O projeto utiliza a pasta raiz `src`.
- O projeto não utiliza Default Package.
- As classes estão organizadas em pacotes.
- As regras financeiras estão concentradas na camada `model`.
- A interface de console está concentrada na camada `presentation`.
- A camada `application` apenas orquestra o fluxo.
- A camada `infrastructure` simula persistência em memória.
- Valores monetários são tratados com `BigDecimal`.
- O histórico é armazenado em uma coleção `List<Movimentacao>`.

---

## Autor

João Pedro Ribeiro Palermo

---

## Disciplina

Domain Driven Design - Java

---

## Curso

Engenharia de Software

---

## Checkpoint

Checkpoint 2 - FIAP Bank ATM - Evolução Orientada a Objetos