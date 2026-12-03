# RaceControl

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![POO](https://img.shields.io/badge/Paradigma-POO-green)

## Sobre o projeto

O **RaceControl** é um sistema de gerenciamento de campeonatos de corrida desenvolvido em Java. Seu objetivo é cadastrar pilotos, registrar resultados de corridas, calcular pontuações e gerar a classificação geral do campeonato.

O projeto foi desenvolvido com finalidade acadêmica, no curso de Sistemas de Informação da SPTech, para aplicar os conceitos de Programação Orientada a Objetos (POO) em um cenário de competição automobilística.

## Funcionalidades

- Cadastro de pilotos profissionais e iniciantes.
- Busca de pilotos pelo número de identificação.
- Registro dos três primeiros colocados de cada corrida.
- Cálculo e acúmulo de pontos conforme a categoria do piloto.
- Classificação geral ordenada por pontuação.
- Validação de números duplicados, pilotos inexistentes e resultados inválidos.
- Tratamento de erros com exception personalizada.

## Regras de pontuação

| Posição | Piloto profissional | Piloto iniciante |
| --- | ---: | ---: |
| 1º lugar | 10 pontos | 8 pontos |
| 2º lugar | 6 pontos | 5 pontos |
| 3º lugar | 4 pontos | 3 pontos |
| Demais posições | 0 pontos | 0 pontos |

Cada piloto deve possuir um número único no campeonato. Um mesmo piloto não pode ocupar duas posições no pódio de uma corrida. Em caso de empate na pontuação geral, é mantida a ordem de cadastro.

As regras de pontuação são fictícias e foram definidas para fins didáticos.

## Conceitos de orientação a objetos

| Conceito | Aplicação no projeto |
| --- | --- |
| Herança | `PilotoProfissional` e `PilotoIniciante` herdam de `Piloto`. |
| Polimorfismo | Cada categoria implementa sua própria versão de `calcularPontos()`. |
| Abstração | `Piloto` é uma classe abstrata. |
| Encapsulamento | Atributos privados e acesso controlado por métodos. |
| Agregação | `Campeonato` mantém uma lista de pilotos. |
| Collections | Uso de `List` e `ArrayList` para armazenar e ordenar os pilotos. |
| Exceptions | Uso de `CorridaInvalidaException`, `throw`, `throws` e `try/catch`. |

## Estrutura do projeto

```text
src/main/java/school/sptech/racecontrol/
├── exceptions/
│   └── CorridaInvalidaException.java
├── model/
│   ├── Piloto.java
│   ├── PilotoProfissional.java
│   └── PilotoIniciante.java
├── service/
│   └── Campeonato.java
└── Main.java
```

## Diagrama de classes UML

O diagrama de classes UML estará disponível dentro do próprio projeto, representando as classes, seus atributos, métodos e relacionamentos.

## Tecnologias utilizadas

- Java 17 ou superior
- Maven
- IntelliJ IDEA
- Draw.io (modelagem UML)

## Como executar

1. Clone ou baixe este repositório.
2. Abra a pasta do projeto no IntelliJ IDEA.
3. Configure o JDK 17 ou superior e importe o `pom.xml` como projeto Maven, se necessário.
4. Localize a classe `Main.java` no pacote `school.sptech.racecontrol`.
5. Execute o método `main`.

## Exemplo de execução

```text
RaceControl Cup
Classificacao geral:
1 - Marina | 13 pontos
2 - Lucas | 10 pontos
3 - Rafael | 10 pontos
4 - Beatriz | 3 pontos
Corrida rejeitada: Um piloto nao pode ocupar duas posicoes.
```

A última mensagem é intencional e demonstra o tratamento da exception quando uma corrida possui um pódio inválido.

## Escopo

O RaceControl funciona pelo console, com dados de demonstração armazenados em memória. Não utiliza banco de dados, interface gráfica, bibliotecas externas ou histórico persistente de corridas.

---

Projeto acadêmico de Programação Orientada a Objetos — SPTech.
