# Sistema Bancário em Java

Projeto de estudo desenvolvido para praticar conceitos fundamentais de Programação Orientada a Objetos (POO) em Java, como parte da preparação para o curso de Análise e Desenvolvimento de Sistemas (ADS).

## Funcionalidades

- Criação de contas com titular, CPF e saldo
- Depósito com validação de valor
- Saque com validação de saldo suficiente
- Conta Premium com limite especial de saque além do saldo disponível
- Tratamento de erros sem interromper a execução do programa
- Persistência dos dados das contas em arquivo de texto

## Conceitos praticados

- **Encapsulamento**: atributos privados com acesso controlado via getters e setters
- **Herança**: classe `ContaPremium` estendendo `Dados`, reaproveitando código através de `extends` e `super()`
- **Polimorfismo**: uso de `@Override` para personalizar o comportamento do método `sacar()` em diferentes tipos de conta
- **Tratamento de exceções**: uso de `throw` e `try/catch` para lidar com valores inválidos e saldo insuficiente
- **Manipulação de arquivos**: escrita de dados em arquivo `.txt` utilizando `FileWriter`
- **Estruturas de dados**: uso de `ArrayList` para armazenar múltiplas contas de tipos diferentes

## Estrutura do projeto