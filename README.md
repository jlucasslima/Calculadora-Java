# Calculadora Básica em Java

Uma calculadora de linha de comando (CLI) interativa desenvolvida em Java. Este projeto permite a execução de operações matemáticas fundamentais de forma contínua, contando com tratamento de erros para entradas inválidas.

## 🚀 Funcionalidades

* **Operações Suportadas:** Adição (`+`), Subtração (`-`), Multiplicação (`x`) e Divisão (`/`).
* **Loop Contínuo:** O programa se mantém em execução solicitando novos cálculos até que seja interrompido pelo usuário.
* **Tratamento de Exceções:** Validação de dados (via `try/catch`) para evitar falhas caso o usuário insira letras ou caracteres especiais no lugar de números.
* **Encerramento Seguro:** Implementação de um `ShutdownHook` que intercepta o comando de saída (`CTRL + C`) e exibe uma mensagem de encerramento amigável no sistema.

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java
* **Conceitos aplicados:** Estruturas de repetição (`while`), estruturas de decisão (`switch-case`), leitura de dados (`Scanner`), manipulação de strings e tratamento de exceções.

## ⚙️ Como Executar

### Pré-requisitos
* Java Development Kit (JDK) instalado no seu ambiente.

### Passo a passo
1. Faça o clone deste repositório ou baixe o arquivo fonte.
2. Abra o seu terminal (ou prompt de comando) e navegue até o diretório onde o arquivo `CalcBasica.java` foi salvo.
3. Compile o código executando o seguinte comando:
   ```bash
   javac CalcBasica.java
