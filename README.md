# README - Urna Cidadã (Simulador Educativo)

## Identificação

**Instituição:** UNIJORGE
**Curso:** Ciências da Computação
**Turma:** C
**Professor(a):** Nirton afonso
**Disciplina:** Programação Orientada a Objetos
**Semestre:** 2026.2

## Integrantes

- Theo Argolo
- Rafael Dantas
- Guilherme Costa

## Sobre o Projeto

Este repositório contém o código-fonte de um simulador educativo de urna eletrônica desenvolvido como parte de um projeto de extensão universitária. O sistema foi construído em linguagem Java com interface gráfica em Java Swing.

A finalidade do software é demonstrar de forma prática e lúdica o funcionamento do processo de votação brasileiro para estudantes do Ensino Médio. O simulador reproduz a votação sequencial para dois cargos: um proporcional (vereador) e um majoritário (prefeito).

A ação de extensão vincula o desenvolvimento técnico de software à formação cidadã de jovens eleitores. A oficina educativa associada ao projeto aborda o funcionamento da urna e a identificação de desinformação e conteúdos gerados por inteligência artificial em contextos eleitorais. Os candidatos utilizados no sistema são fictícios para manter o caráter apartidário da iniciativa.

## Funcionamento do Sistema

O sistema opera em três etapas sequenciais:

1. **Tela Inicial:** O mesário ou operador libera o início da votação clicando no botão "Iniciar Votação".
2. **Votação:** O eleitor digita o número do candidato para o cargo de vereador, confirma o voto e repete o processo para o cargo de prefeito. Votos com números não cadastrados são contabilizados como nulos.
3. **Tela Final:** O sistema exibe a mensagem de encerramento. O botão "Próximo Eleitor" reinicia o fluxo para a próxima votação.

A transição entre as telas é feita por um único painel principal utilizando o componente CardLayout do Java Swing. Isso evita a abertura de múltiplas janelas e mantém a fluidez da experiência.

## Arquitetura do Código

O projeto foi organizado em cinco arquivos principais localizados na pasta `src`, seguindo o paradigma de Programação Orientada a Objetos:

- **Candidato.java:** Modelo que representa os candidatos fictícios, armazenando número, nome e cargo.
- **Voto.java:** Modelo que registra o número digitado e o cargo correspondente.
- **UrnaController.java:** Classe responsável pela lógica de negócio e controle do fluxo. Mantém a lista de candidatos, processa a validação dos números e gerencia a sequência de votação.
- **TelaUrna.java:** Classe de interface gráfica. Constrói os painéis de início, votação e fim, além de gerenciar a troca de telas via CardLayout.
- **Main.java:** Ponto de entrada do programa. Inicializa a interface e conecta a tela ao controlador.

## Requisitos Técnicos e Execução

- Java Development Kit (JDK) versão 11 ou superior.
- Ambiente de desenvolvimento IntelliJ IDEA (recomendado) ou compilador Java via linha de comando.

Para executar o projeto:

1. Clone o repositório.
2. Abra a pasta do projeto na IDE.
3. Compile e execute o arquivo `Main.java`.
4. Interaja com o sistema pela janela da urna.

## Persistência de Dados

A versão atual do sistema registra os votos em memória durante a execução e exibe os dados no console de depuração. O armazenamento em nuvem via Firebase (Cloud Firestore) foi previsto no escopo original do projeto. A integração com o banco de dados NoSQL será implementada como etapa posterior do desenvolvimento ou mantida como documentação de arquitetura para a entrega do protótipo funcional.

## Repositório

O código-fonte e os materiais de apoio educativos estão disponíveis neste repositório do GitHub. A pasta `out` e arquivos de credenciais não são versionados, conforme regras de segurança estabelecidas no arquivo `.gitignore`.
