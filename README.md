README - Urna Cidadã (Simulador Educativo)
Identificação
Instituição: UNIJORGE
Curso: Ciências da Computação
Turma: C
Professor(a): Nirton Afonso
Disciplina: Programação Orientada a Objetos
Semestre: 2026.2

Integrantes
Theo Argolo

Rafael Dantas

Guilherme Costa

Sobre o Projeto
Este repositório contém o código-fonte de um simulador educativo de urna eletrônica desenvolvido como parte de um projeto de extensão universitária. O sistema foi construído em linguagem Java com interface gráfica em Java Swing.

A finalidade do software é demonstrar de forma prática e lúdica o funcionamento do processo de votação brasileiro para estudantes do Ensino Médio. O simulador reproduz a votação sequencial para dois cargos: um proporcional (vereador) e um majoritário (prefeito).

A ação de extensão vincula o desenvolvimento técnico de software à formação cidadã de jovens eleitores. A oficina educativa associada ao projeto aborda o funcionamento da urna e a identificação de desinformação e conteúdos gerados por inteligência artificial em contextos eleitorais. Os candidatos utilizados no sistema são fictícios para manter o caráter apartidário da iniciativa.

Funcionamento do Sistema
O sistema opera em três etapas sequenciais:

Tela Inicial: O mesário libera o início da votação clicando no botão "Iniciar Votação" e digitando a senha de acesso (99999). O sistema exibe a Zerésima, um relatório inicial que comprova que não há votos registrados antes do início.

Votação: O eleitor digita o número do candidato para o cargo de vereador, confirma o voto e repete o processo para o cargo de prefeito. Votos com números não cadastrados são contabilizados como nulos.

Encerramento: O mesário encerra a votação com a mesma senha. O sistema exibe o Relatório Final com a apuração dos votos.

A transição entre as telas é feita por um único painel principal utilizando o componente CardLayout do Java Swing. Isso evita a abertura de múltiplas janelas e mantém a fluidez da experiência.

Arquitetura do Código
O projeto foi organizado em arquivos localizados na pasta src, seguindo o paradigma de Programação Orientada a Objetos:

Candidato.java: Modelo que representa os candidatos fictícios, armazenando número, nome e cargo.

Voto.java: Modelo que registra o número digitado, o cargo correspondente e o timestamp da votação (essencial para o Firebase).

UrnaController.java: Classe responsável pela lógica de negócio, controle do fluxo e integração com o banco de dados. Processa a validação dos números e gerencia a sequência de votação.

TelaUrna.java: Classe de interface gráfica. Constrói os painéis de início, votação e fim, além de gerenciar a troca de telas via CardLayout e a validação do teclado numérico.

FirebaseConfig.java: Classe responsável por inicializar a conexão com o Cloud Firestore usando as credenciais da conta de serviço.

Main.java: Ponto de entrada do programa. Inicializa a interface e conecta a tela ao controlador.

Requisitos Técnicos e Execução
Java Development Kit (JDK) versão 11 ou superior.

Ambiente de desenvolvimento IntelliJ IDEA (recomendado) ou compilador Java via linha de comando.

Maven (para gerenciar as dependências do Firebase).

Para executar o projeto:

Clone o repositório.

Abra a pasta do projeto na IDE.

Sincronize as dependências do Maven.

Compile e execute o arquivo Main.java.

Interaja com o sistema pela janela da urna.

Persistência de Dados
O sistema foi projetado para registrar os votos em nuvem utilizando o Firebase (Cloud Firestore). A conexão é inicializada pela classe FirebaseConfig. Para o correto funcionamento, o arquivo de credenciais serviceAccountKey.json deve ser gerado no console do Firebase e inserido na pasta src/resources (o arquivo está listado no .gitignore por questões de segurança).

Nota de desenvolvimento: A versão atual também mantém uma cópia dos votos em memória para garantir que a urna não pare de funcionar caso a conexão com a internet falhe durante a votação.

Repositório
O código-fonte e os materiais de apoio educativos estão disponíveis neste repositório do GitHub. A pasta out e arquivos de credenciais não são versionados, conforme regras de segurança estabelecidas no arquivo .gitignore.

