# 🏦 Banco do Isaac

Sistema bancário simples feito em **Java**, executado no terminal. Permite consultar saldo, depositar e sacar dinheiro por meio de um menu interativo.

## ✨ Funcionalidades

- Ver saldo atual
- Depositar dinheiro
- Sacar dinheiro
- Menu em loop até o usuário escolher sair
- Tratamento de opção inválida

## 🛠️ Tecnologias

- Java 8+
- `Scanner` para entrada de dados
- Estruturas de repetição (`do...while`) e condicionais (`if / else if / else`)

## ▶️ Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/SEU-USUARIO/banco-java.git
   cd banco-java
   ```
2. Compile:
   ```bash
   javac bancoJava.java
   ```
3. Execute:
   ```bash
   java bancoJava
   ```

## 💻 Exemplo de uso

```
=========BANCO DO ISAAC=========
1 - Ver Saldo
2 - Depositar Dinheiro
3 - Sacar Dinheiro
4 - Sair
=========================
Digite um número: 2
Digite o valor que você quer depositar:
150.50
Você depositou: 150.5
```

## 🚀 Próximas melhorias

- [ ] Impedir saque maior que o saldo disponível
- [ ] Bloquear depósitos e saques com valores negativos ou zero
- [ ] Tratar entradas inválidas (letras no lugar de números) com `try/catch`
- [ ] Formatar valores em reais (`R$ 0,00`)
- [ ] Criar classe `Conta` (orientação a objetos)
- [ ] Histórico de transações

## 📚 Objetivo

Projeto de estudo para praticar lógica de programação, entrada e saída de dados e controle de fluxo em Java.

## 👤 Autor

**Isaac Abrahão Vieira de Lima**
Estudante de Análise e Desenvolvimento de Sistemas e Engenharia de Software
Paulista/PE
