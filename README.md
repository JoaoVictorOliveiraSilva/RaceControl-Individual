# RaceControl

Sistema de gerenciamento de campeonato de corridas desenvolvido em Java para o curso de Sistemas de Informação da SPTech. O projeto aplica programação orientada a objetos e integra uma interface de linha de comando (CLI) a um banco de dados MySQL.

## Funcionalidades

- Cadastrar pilotos profissionais (com equipe) e iniciantes (com meses de experiência).
- Listar os pilotos cadastrados no MySQL, incluindo os atributos das subclasses.
- Buscar um piloto pelo número de identificação.
- Registrar os três primeiros colocados de uma corrida e atualizar os pontos no banco.
- Exibir a classificação geral por pontuação.
- Validar números duplicados, categorias, dados inválidos e pódios com pilotos repetidos ou inexistentes.

Os dados permanecem no banco ao fechar e reabrir o programa. O sistema representa um único campeonato; registra os pontos acumulados, não um histórico individual de corridas.

## Regras de pontuação

| Posição | Profissional | Iniciante |
| --- | ---: | ---: |
| 1º | 10 | 8 |
| 2º | 6 | 5 |
| 3º | 4 | 3 |
| Demais | 0 | 0 |

Em caso de empate, o menor número de identificação aparece primeiro. As regras são fictícias e foram criadas para fins didáticos. Os três acréscimos de pontos de uma corrida são gravados em uma transação SQL: se uma atualização falhar, a operação é desfeita.

## Conceitos aplicados

| Conceito | Aplicação |
| --- | --- |
| Abstração | `Piloto` é uma classe abstrata. |
| Herança | `PilotoProfissional` e `PilotoIniciante` estendem `Piloto`. |
| Polimorfismo | Cada subclasse sobrescreve `calcularPontos()`. |
| Encapsulamento | Atributos privados e métodos de acesso e validação. |
| Collections | `List<Piloto>` e `ArrayList` para resultados da consulta e classificação. |
| Exceptions | `CorridaInvalidaException`, `SQLException`, `throw`, `throws` e `try/catch`. |
| JDBC e DAO | `Conexao` conecta ao MySQL; `PilotoDAO` executa SQL com parâmetros. |

## Estrutura

```text
RaceControl/
├── database/
│   └── script.sql
├── src/main/java/school/sptech/racecontrol/
│   ├── dao/PilotoDAO.java
│   ├── database/Conexao.java
│   ├── exceptions/CorridaInvalidaException.java
│   ├── model/
│   │   ├── Piloto.java
│   │   ├── PilotoProfissional.java
│   │   └── PilotoIniciante.java
│   ├── service/Campeonato.java
│   └── Main.java
├── database.properties.example
├── Diagrama_pilotos.drawio.png
├── RaceControl.drawio
├── pom.xml
├── .gitignore
└── README.md
```

## Diagrama UML

O diagrama de classes atualizado está disponível dentro do próprio projeto, em formato editável para o Draw.io e em imagem PNG.

## Como executar

### Pré-requisitos

- JDK 17 ou superior.
- IntelliJ IDEA com Maven (o Maven baixa o MySQL Connector/J declarado no `pom.xml`).
- MySQL Server 8.0.16 ou superior, em execução. O MySQL Workbench é opcional para executar o script.

### Configuração

1. Abra a pasta `RaceControl` no IntelliJ e importe o `pom.xml` como projeto Maven. Aguarde o carregamento das dependências.
2. Abra uma conexão no MySQL Workbench e execute o arquivo completo `database/script.sql`. O script cria o banco `racecontrol` e a tabela `piloto` sem apagar registros existentes.
3. Na raiz do projeto, faça uma cópia de `database.properties.example` com o nome `database.properties`. No PowerShell:

   ```powershell
   Copy-Item database.properties.example database.properties
   ```

4. Abra `database.properties` e preencha o usuário e a senha do seu MySQL. A URL padrão aponta para `localhost:3306/racecontrol`. Altere a porta se necessário. O arquivo com as credenciais é ignorado pelo Git.
5. Execute `Main.java`. A pasta de trabalho da configuração Run deve ser a raiz do projeto. O console deve mostrar `Conexao com MySQL realizada!` e o menu.

```text
========== RaceControl Cup ==========
1 - Cadastrar piloto
2 - Listar pilotos
3 - Buscar piloto pelo numero
4 - Registrar corrida
5 - Exibir classificacao
0 - Sair
```

### Teste manual no MySQL

Em um banco novo, cadastre pelo menu:

| Número | Nome | Categoria | Atributo específico |
| ---: | --- | --- | --- |
| 44 | Lucas | Profissional | Ferrari |
| 16 | Rafael | Profissional | Mercedes |
| 23 | Marina | Iniciante | 12 meses |
| 7 | Beatriz | Iniciante | 6 meses |

Liste e busque os pilotos. Registre os pódios `44, 23, 16` e `23, 16, 7`. A classificação esperada é Marina (13), Rafael (10), Lucas (10) e Beatriz (3). Tente registrar `44, 44, 23`: o sistema deve rejeitar a operação sem alterar pontos. Tente também cadastrar um número repetido e buscar um inexistente. Feche e reabra o programa para confirmar a persistência. No Workbench, consulte:

```sql
USE racecontrol;
SELECT * FROM piloto ORDER BY pontos DESC, numero;
```

Se o banco já contiver esses números, use outros números disponíveis; não apague dados existentes apenas para testar.

## Escopo

Projeto acadêmico em Java puro, com JDBC e MySQL. Não utiliza interface gráfica, frameworks web ou serviços externos. A aplicação foi planejada para execução local e didática, sem autenticação de usuários.
