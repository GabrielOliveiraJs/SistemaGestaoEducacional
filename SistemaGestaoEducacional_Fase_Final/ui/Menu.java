package ui;

import java.util.List;
import java.util.Scanner;
import model.*;
import service.EducacionalService;

public class Menu {

  private EducacionalService service;
  private Scanner scanner;

  // Construtor
  public Menu(EducacionalService service) {
    this.service = service;
    this.scanner = new Scanner(System.in);
  }

  // Inicia o sistema
  public void iniciar() {
    String opcao;

    do {
      System.out.println("\n====================================");
      System.out.println(" EDUCONNECT - MENU PRINCIPAL");
      System.out.println("====================================");
      System.out.println("1 - Entrar no sistema");
      System.out.println("0 - Encerrar sistema");

      opcao = lerTexto("Escolha uma opção: ");

      switch (opcao) {
        case "1":
          realizarLogin();
          break;
        case "0":
          System.out.println("Encerrando o sistema...");
          break;
        default:
          System.out.println("Opção inválida. Tente novamente.");
      }
    } while (!opcao.equals("0"));

    scanner.close();

    System.out.println("\nExecução finalizada!");
  }

  // Autenticação do usuário
  private void realizarLogin() {
    System.out.println("\n--- AUTENTICAÇÃO ---");

    String login = lerTexto("Login: ");
    String senha = lerTexto("Senha: ");

    Usuario usuario = service.autenticar(login, senha);

    if (usuario == null) {
      System.out.println("Acesso negado. Login ou senha incorretos.");
      return;
    }

    System.out.println("Acesso autorizado.");
    System.out.println("Bem-vindo, " + usuario.getNome());
    System.out.println("Perfil: " + usuario.getPerfil());

    try {
      if (usuario instanceof Administrador) {
        menuAdministrador();
      } else if (usuario instanceof Professor) {
        menuProfessor();
      } else if (usuario instanceof Aluno) {
        menuAluno((Aluno) usuario);
      }
    } finally {
      service.sair();
    }
  }

  // Menu administrativo
  private void menuAdministrador() {
    String opcao;

    do {
      System.out.println("\n====================================");
      System.out.println(" MENU DO ADMINISTRADOR");
      System.out.println("====================================");
      System.out.println("1 - Cadastrar aluno");
      System.out.println("2 - Cadastrar professor");
      System.out.println("3 - Cadastrar curso");
      System.out.println("4 - Criar turma");
      System.out.println("5 - Matricular aluno em turma");
      System.out.println("6 - Remover aluno de turma");
      System.out.println("7 - Registrar avaliação");
      System.out.println("8 - Relatórios de alunos");
      System.out.println("9 - Relatórios de professores");
      System.out.println("10 - Relatórios de cursos");
      System.out.println("11 - Relatórios de turmas e avaliações");
      System.out.println("12 - Relatórios gerais");
      System.out.println("13 - Estatísticas gerais");
      System.out.println("0 - Sair da conta");

      opcao = lerTexto("Escolha uma opção: ");

      try {
        switch (opcao) {
          case "1":
            cadastrarAluno();
            break;
          case "2":
            cadastrarProfessor();
            break;
          case "3":
            cadastrarCurso();
            break;
          case "4":
            criarTurma();
            break;
          case "5":
            matricularAluno();
            break;
          case "6":
            removerAluno();
            break;
          case "7":
            registrarAvaliacao();
            break;
          case "8":
            gerarRelatorios(service.listarAlunos());
            break;
          case "9":
            gerarRelatorios(service.listarProfessores());
            break;
          case "10":
            gerarRelatorios(service.listarCursos());
            break;
          case "11":
            service.exibirTurmasEAvaliacoes();
            break;
          case "12":
            gerarRelatorios(service.listarTodosRelatorios());
            service.exibirTurmasEAvaliacoes();
            exibirEstatisticas();
            break;
          case "13":
            exibirEstatisticas();
            break;
          case "0":
            System.out.println("Sessão encerrada.");
            break;
          default:
            System.out.println("Opção inválida. Tente novamente.");
        }
      } catch (IllegalArgumentException e) {
        System.out.println("Operação rejeitada: " + e.getMessage());
      }
    } while (!opcao.equals("0"));
  }

  // Menu do professor
  private void menuProfessor() {
    String opcao;

    do {
      System.out.println("\n====================================");
      System.out.println(" MENU DO PROFESSOR");
      System.out.println("====================================");
      System.out.println("1 - Consultar minhas turmas e avaliações");
      System.out.println("2 - Registrar avaliação");
      System.out.println("0 - Sair da conta");

      opcao = lerTexto("Escolha uma opção: ");

      try {
        switch (opcao) {
          case "1":
            service.exibirTurmasEAvaliacoes();
            break;
          case "2":
            registrarAvaliacao();
            break;
          case "0":
            System.out.println("Sessão encerrada.");
            break;
          default:
            System.out.println("Opção inválida. Tente novamente.");
        }
      } catch (IllegalArgumentException e) {
        System.out.println("Operação rejeitada: " + e.getMessage());
      }
    } while (!opcao.equals("0"));
  }

  // Menu do aluno
  private void menuAluno(Aluno aluno) {
    String opcao;

    do {
      System.out.println("\n====================================");
      System.out.println(" MENU DO ALUNO");
      System.out.println("====================================");
      System.out.println("1 - Consultar meus dados");
      System.out.println("2 - Consultar minhas avaliações");
      System.out.println("0 - Sair da conta");

      opcao = lerTexto("Escolha uma opção: ");

      try {
        switch (opcao) {
          case "1":
            aluno.gerarRelatorio();
            break;
          case "2":
            service.exibirMinhasAvaliacoes();
            break;
          case "0":
            System.out.println("Sessão encerrada.");
            break;
          default:
            System.out.println("Opção inválida. Tente novamente.");
        }
      } catch (IllegalArgumentException e) {
        System.out.println("Operação rejeitada: " + e.getMessage());
      }
    } while (!opcao.equals("0"));
  }

  // Cadastro interativo de aluno
  private void cadastrarAluno() {
    System.out.println("\n--- CADASTRO DE ALUNO ---");

    exibirCursosDisponiveis();

    String nome = lerTexto("Nome: ");
    String matricula = lerTexto("Matrícula: ");
    String codigoCurso = lerTexto("Código do curso: ");
    String login = lerTexto("Login: ");
    String senha = lerTexto("Senha: ");

    service.cadastrarAluno(nome, matricula, codigoCurso, login, senha);

    System.out.println("Aluno cadastrado com sucesso!");
  }

  // Cadastro interativo de professor
  private void cadastrarProfessor() {
    System.out.println("\n--- CADASTRO DE PROFESSOR ---");

    String nome = lerTexto("Nome: ");
    String especialidade = lerTexto("Especialidade: ");
    String registro = lerTexto("Registro: ");
    String login = lerTexto("Login: ");
    String senha = lerTexto("Senha: ");

    service.cadastrarProfessor(nome, especialidade, registro, login, senha);

    System.out.println("Professor cadastrado com sucesso!");
  }

  // Cadastro interativo de curso
  private void cadastrarCurso() {
    System.out.println("\n--- CADASTRO DE CURSO ---");
    System.out.println("1 - Presencial");
    System.out.println("2 - EAD");

    String modalidade = lerTexto("Modalidade: ");

    if (!modalidade.equals("1") && !modalidade.equals("2")) {
      throw new IllegalArgumentException("Modalidade inválida.");
    }

    String nome = lerTexto("Nome do curso: ");
    String codigo = lerTexto("Código do curso: ");

    int cargaHoraria = lerInteiro("Carga horária: ");

    Curso curso;

    if (modalidade.equals("1")) {
      String sala = lerTexto("Sala de aula: ");

      curso = new CursoPresencial(nome, codigo, cargaHoraria, sala);
    } else {
      String plataforma = lerTexto("Plataforma virtual: ");

      curso = new CursoEAD(nome, codigo, cargaHoraria, plataforma);
    }

    service.cadastrarCurso(curso);

    System.out.println("Curso cadastrado com sucesso!");
  }

  // Criação interativa de turma
  private void criarTurma() {
    System.out.println("\n--- CRIAÇÃO DE TURMA ---");

    exibirCursosDisponiveis();
    exibirProfessoresDisponiveis();

    String codigo = lerTexto("Código da turma: ");
    String codigoCurso = lerTexto("Código do curso: ");

    String registroProfessor = lerTexto("Registro do professor: ");

    service.criarTurma(codigo, registroProfessor, codigoCurso);

    System.out.println("Turma criada com sucesso!");
  }

  // Matrícula interativa
  private void matricularAluno() {
    System.out.println("\n--- MATRÍCULA EM TURMA ---");

    exibirTurmasDisponiveis();
    exibirAlunosDisponiveis();

    String codigoTurma = lerTexto("Código da turma: ");
    String matricula = lerTexto("Matrícula do aluno: ");

    service.matricularAluno(codigoTurma, matricula);

    System.out.println("Matrícula realizada com sucesso!");
  }

  // Remoção de aluno
  private void removerAluno() {
    System.out.println("\n--- REMOÇÃO DE ALUNO ---");

    exibirTurmasDisponiveis();

    String codigoTurma = lerTexto("Código da turma: ");
    String matricula = lerTexto("Matrícula do aluno: ");

    service.removerAlunoDaTurma(codigoTurma, matricula);

    System.out.println("Remoção realizada com sucesso!");
  }

  // Registro interativo de avaliação
  private void registrarAvaliacao() {
    System.out.println("\n--- REGISTRO DE AVALIAÇÃO ---");

    String codigoTurma = lerTexto("Código da turma: ");
    String matricula = lerTexto("Matrícula do aluno: ");
    String descricao = lerTexto("Descrição da avaliação: ");

    double nota = lerDecimal("Nota: ");

    service.registrarAvaliacao(codigoTurma, matricula, descricao, nota);

    System.out.println("Avaliação cadastrada com sucesso!");
  }

  // Relatórios polimórficos
  private void gerarRelatorios(List<? extends Relatorio> lista) {
    if (lista.isEmpty()) {
      System.out.println("Nenhum registro encontrado.");
      return;
    }

    for (Relatorio item : lista) {
      item.gerarRelatorio();

      System.out.println("------------------------------------");
    }
  }

  // Exibe estatísticas gerais
  private void exibirEstatisticas() {
    System.out.println("\n--- ESTATÍSTICAS GERAIS ---");

    System.out.println("Total de alunos: " + service.listarAlunos().size());

    System.out.println(
      "Total de professores: " + service.listarProfessores().size()
    );

    System.out.println("Total de cursos: " + service.listarCursos().size());

    System.out.println("Total de turmas: " + service.listarTurmas().size());

    int totalMatriculas = 0;

    for (Turma turma : service.listarTurmas()) {
      totalMatriculas += turma.getQuantidadeAlunos();
    }

    System.out.println("Total de matrículas em turmas: " + totalMatriculas);
  }

  // Lista os cursos disponíveis
  private void exibirCursosDisponiveis() {
    System.out.println("\nCursos disponíveis:");

    for (Curso curso : service.listarCursos()) {
      System.out.println(curso.getCodigo() + " - " + curso.getNome());
    }
  }

  // Lista os professores disponíveis
  private void exibirProfessoresDisponiveis() {
    System.out.println("\nProfessores disponíveis:");

    for (Professor professor : service.listarProfessores()) {
      System.out.println(professor.getRegistro() + " - " + professor.getNome());
    }
  }

  // Lista os alunos disponíveis
  private void exibirAlunosDisponiveis() {
    System.out.println("\nAlunos disponíveis:");

    for (Aluno aluno : service.listarAlunos()) {
      System.out.println(aluno.getMatricula() + " - " + aluno.getNome());
    }
  }

  // Lista as turmas disponíveis
  private void exibirTurmasDisponiveis() {
    System.out.println("\nTurmas disponíveis:");

    for (Turma turma : service.listarTurmas()) {
      System.out.println(
        turma.getCodigo() + " - " + turma.getCurso().getNome()
      );
    }
  }

  // Leitura de texto
  private String lerTexto(String mensagem) {
    System.out.print(mensagem);

    return scanner.nextLine().trim();
  }

  // Leitura de número inteiro
  private int lerInteiro(String mensagem) {
    try {
      return Integer.parseInt(lerTexto(mensagem));
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Informe um número inteiro válido.");
    }
  }

  // Leitura de número decimal
  private double lerDecimal(String mensagem) {
    try {
      String valor = lerTexto(mensagem).replace(",", ".");

      return Double.parseDouble(valor);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Informe um valor numérico válido.");
    }
  }
}
