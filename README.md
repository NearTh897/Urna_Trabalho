# README - Urna Cidadã (Simulador Educativo)

## Identificação
**Instituição:** UNIJORGE
**Curso:** Ciências da Computação
**Turma:** C
**Professor(a):** Nirton Afonso
**Disciplina:** Programação Orientada a Objetos
**Semestre:** 2026.2

## Integrantes
- Theo Argolo
- Rafael Dantas
- Guilherme Costa

## Sobre o Projeto
Este repositório contém o código-fonte de um simulador educativo de urna eletrônica desenvolvido como parte de um projeto de extensão universitária. O sistema foi construído em linguagem Java com interface gráfica em Java Swing, utilizando como base estrutural o projeto MVC disponibilizado pelo professor para a AV3.

A finalidade do software é demonstrar de forma prática e lúdica o funcionamento do processo de votação brasileiro para estudantes do Ensino Médio. O simulador reproduz a votação sequencial para dois cargos: um proporcional (vereador) e um majoritário (prefeito). Os candidatos utilizados no sistema são fictícios para manter o caráter apartidário da iniciativa.

## Funcionamento do Sistema
O sistema opera com as seguintes etapas:
1. **Abertura:** O mesário insere a senha administrativa (99999) para liberar a urna e gerar a Zerésima (relatório inicial zerado).
2. **Votação:** O eleitor digita o número do candidato utilizando o teclado numérico na tela, confirma o voto e repete o processo para o segundo cargo. Votos com números não cadastrados são contabilizados como nulos.
3. **Encerramento:** O mesário insere a senha novamente para encerrar a votação e gerar o Relatório Final com a apuração dos votos.

## Arquitetura e Design
O projeto segue o padrão MVC (Model-View-Controller) e conta com:
- **Model:** Classes que representam os candidatos, cargos e linhas de relatório.
- **View:** Interface gráfica customizada com fontes legíveis (Arial e Courier New), teclado numérico estilizado, cores de feedback (verde para confirmar, laranja para corrigir) e exibição de foto e dados do candidato.
- **Controller:** Classe `EleicaoController` que gerencia o estado da urna (aberta, fechada, em votação).
- **Persistência:** O sistema está preparado para receber a integração com o Firebase, mas atualmente opera com persistência em memória.

## Requisitos Técnicos e Execução
- Java Development Kit (JDK) versão 11 ou superior.
- Ambiente de desenvolvimento IntelliJ IDEA.

Para executar:
1. Clone o repositório.
2. Abra a pasta na IDE e aguarde o carregamento das dependências Maven.
3. Compile e execute o arquivo `MainUrnaEletronica.java` (ou `Main.java`, dependendo de como está na sua pasta src).

## Repositório
O código-fonte está disponível neste repositório do GitHub. A pasta `out`, arquivos de configuração da IDE e chaves de API não são versionados, conforme regras de segurança estabelecidas no arquivo `.gitignore`.
