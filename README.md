# 🛡️ Tratamento de Exceções e Resiliência de Código (Java Exceptions)

Este repositório foi criado para demonstrar a aplicação prática de estruturas de controle e tratamento de erros utilizando os blocos `try-catch` em Java.

## 🎯 Por que tratar Exceções?

Uma exceção é um evento indesejado que interrompe o fluxo normal de execução do programa. O tratamento de exceções garante que, mesmo diante de entradas de dados incorretas ou falhas de lógica em tempo de execução (*runtime*), o software consiga se recuperar, emitir alertas amigáveis e continuar sua execução sem sofrer uma interrupção fatal (*crash*).

## 🚀 Estruturas e Exceções Tratadas no Projeto

No cenário proposto, o sistema lê dados espaçados via console, armazena em um vetor e solicita um índice numérico para exibição. Duas falhas potenciais foram mapeadas e blindadas:

* **`ArrayIndexOutOfBoundsException`**: Disparada quando o usuário solicita um índice menor que zero ou maior/igual ao tamanho do vetor gerado. O bloco `catch` intercepta o erro e evita o encerramento do programa.
* **`InputMismatchException`**: Pertencente ao pacote `java.util`, ocorre quando o método `sc.nextInt()` tenta ler um valor que não se qualifica como um número inteiro (como caracteres de texto ou símbolos).

### Fluxo de Controle

```text
[Início do Programa] 
       ↓
   [Bloco TRY] → (Se ocorrer falha) → [Bloco CATCH Específico]
       ↓                                       ↓
(Execução Normal)                       (Tratamento do Erro)
       ↳ ─────────────── 向 ───────────────────┘
                        ↓
             [Continua a Execução]
                        ↓
                [Fim do Programa]

```

## 📂 Estrutura de Arquivos

* `exceções/Program.java`: Classe contendo a lógica de captura de dados via console, isolamento do bloco de risco (`try`), e gerenciamento de múltiplos escudos de captura (`catch`).

## 💻 Exemplos de Comportamento no Console

### Cenário 1: Entrada Inválida de Índice (Fora do Vetor)

```text
Lucas Java Backend
5
Você digitou uma posição que não existe!
Fim do progama!

```

### Cenário 2: Entrada com Tipo de Dado Incorreto

```text
Lucas Java Backend
texto
Você digitou um caractere que não é número!
Fim do progama!

```

## 📄 Licença

Este projeto está sob a licença MIT.

---

*Projeto de portfólio desenvolvido por Roberto Carlos para fixação de conceitos de robustez e tratamento de erros em Java.*

---
