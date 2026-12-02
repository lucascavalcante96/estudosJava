# Estudos de Lógica de Programação em Java

[![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Status](https://img.shields.io/badge/Status-Em%20Andamento-brightgreen?style=flat-square)](https://github.com/lucascavalcante96/estudosJava)
[![Git](https://img.shields.io/badge/Git-F05032?style=flat-square&logo=git&logoColor=white)](https://git-scm.com/)

## Sobre o Projeto

Este repositório reúne soluções em **Java puro (console)** para os exercícios clássicos de lógica de programação da lista da **Python Brasil / Dunossauro** ([exercicios.dunossauro.com](https://exercicios.dunossauro.com/)).

Embora os enunciados originais tenham sido concebidos para Python, resolvê-los em Java exige atenção explícita à tipagem estática, gerenciamento de entrada e saída via console, estruturas de controle e organização em classes/métodos. O foco aqui é consolidar os fundamentos da linguagem e o raciocínio algorítmico antes de avançar para ecossistemas maiores ou frameworks como Spring.

## Tecnologias e Ferramentas

- **Linguagem:** Java (JDK)
- **IDE:** IntelliJ IDEA
- **Versionamento:** Git e GitHub

## Estrutura de Pastas

A organização segue a divisão temática dos exercícios, agrupando as classes de resolução por assunto dentro de `src`:

```text
estudosJava/
├── src/
│   ├── estrutura_sequencial/
│   ├── estrutura_de_decisao/
│   ├── estrutura_de_repeticao/
│   ├── listas/
│   ├── funcoes/
│   ├── strings/
│   ├── arquivos/
│   └── classes/
├── .gitignore
└── README.md
```

## Progresso dos Estudos

| # | Categoria | Adaptação para Java | Pasta | Status |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Estrutura Sequencial | Tipos primitivos, operadores e `Scanner` | [`src/estrutura_sequencial`](https://github.com/lucascavalcante96/estudosJava/tree/main/src/estrutura_sequencial) | - [ ] |
| 2 | Estrutura de Decisão | `if`, `else if`, `else` e `switch` | [`src/estrutura_de_decisao`](https://github.com/lucascavalcante96/estudosJava/tree/main/src/estrutura_de_decisao) | - [ ] |
| 3 | Estrutura de Repetição | `for`, `while`, `do-while`, `break` e `continue` | [`src/estrutura_de_repeticao`](https://github.com/lucascavalcante96/estudosJava/tree/main/src/estrutura_de_repeticao) | - [ ] |
| 4 | Listas | `Arrays` e `ArrayList` | [`src/listas`](https://github.com/lucascavalcante96/estudosJava/tree/main/src/listas) | - [ ] |
| 5 | Funções | Métodos (`static`, parâmetros e retorno) | [`src/funcoes`](https://github.com/lucascavalcante96/estudosJava/tree/main/src/funcoes) | - [ ] |
| 6 | Strings | `String`, `StringBuilder` e métodos da classe `String` | [`src/strings`](https://github.com/lucascavalcante96/estudosJava/tree/main/src/strings) | - [ ] |
| 7 | Arquivos | Leitura e escrita (`java.io` / `java.nio.file`) | [`src/arquivos`](https://github.com/lucascavalcante96/estudosJava/tree/main/src/arquivos) | - [ ] |
| 8 | Classes | Modelagem, atributos, construtores e encapsulamento | [`src/classes`](https://github.com/lucascavalcante96/estudosJava/tree/main/src/classes) | - [ ] |

## Como Executar

### Pré-requisitos

- **Java JDK** instalado e configurado no `PATH` (`java -version` e `javac -version`).
- **Git** instalado.

### 1. Clonar o repositório

```bash
git clone https://github.com/lucascavalcante96/estudosJava.git
cd estudosJava
```

### 2. Compilar e executar via terminal

Supondo uma classe `Exercicio01.java` dentro de `src/estrutura_sequencial`:

```bash
# Compila gerando os .class na pasta out
javac -d out src/estrutura_sequencial/Exercicio01.java

# Executa a classe
java -cp out estrutura_sequencial.Exercicio01
```

### 3. Executar via IntelliJ IDEA

1. Abra o **IntelliJ IDEA** e selecione **Open**, apontando para a pasta `estudosJava`.
2. Certifique-se de que a pasta `src` está marcada como **Sources Root** e que um **Project SDK** (JDK) válido está selecionado nas configurações do projeto.
3. Navegue até a classe desejada dentro de `src`, clique com o botão direito sobre o arquivo e selecione **Run '<NomeDaClasse>.main()'**.
