package service;

import java.util.ArrayList;
import java.util.List;
import model.*;
import repository.EducacionalRepository;

public class EducacionalService {

  private EducacionalRepository repository;
  private Usuario usuarioLogado;

  // Construtor
  public EducacionalService(EducacionalRepository repository) {
    this.repository = repository;
  }

  // Retorna todos os usuários cadastrados
  private List<Usuario> listarUsuarios() {
    List<Usuario> usuarios = new ArrayList<>();

    usuarios.addAll(repository.listarAlunos());
    usuarios.addAll(repository.listarProfessores());
    usuarios.addAll(repository.listarAdministradores());

    return usuarios;
  }

  // Verifica se um login já está cadastrado
  private void validarLogin(String login) {
    for (Usuario usuario : listarUsuarios()) {
      if (usuario.getLogin().equals(login)) {
        throw new IllegalArgumentException("Login já cadastrado.");
      }
    }
  }

  // Autenticação dos diferentes perfis
  public Usuario autenticar(String login, String senha) {
    usuarioLogado = null;

    for (Usuario usuario : listarUsuarios()) {
      Autenticacao autenticavel = (Autenticacao) usuario;

      if (autenticavel.autenticar(login, senha)) {
        usuarioLogado = usuario;
        return usuario;
      }
    }

    return null;
  }

  // Encerra a sessão
  public void sair() {
    usuarioLogado = null;
  }

  // Verifica a permissão administrativa
  private void exigirAdministrador() {
    if (!(usuarioLogado instanceof Administrador)) {
      throw new IllegalArgumentException("Acesso não autorizado.");
    }
  }

  // Verifica a permissão de acesso à turma
  private void exigirAcessoTurma(Turma turma) {
    if (usuarioLogado instanceof Administrador) {
      return;
    }

    if (usuarioLogado instanceof Professor) {
      Professor professor = (Professor) usuarioLogado;

      if (turma.getProfessor().getRegistro().equals(professor.getRegistro())) {
        return;
      }
    }

    throw new IllegalArgumentException("Acesso não autorizado a esta turma.");
  }

  // Cadastro de curso
  public void cadastrarCurso(Curso curso) {
    exigirAdministrador();

    if (repository.buscarCurso(curso.getCodigo()) != null) {
      throw new IllegalArgumentException("Código de curso já cadastrado.");
    }

    repository.salvarCurso(curso);
  }

  // Cadastro de aluno
  public void cadastrarAluno(
    String nome,
    String matricula,
    String codigoCurso,
    String login,
    String senha
  ) {
    exigirAdministrador();

    if (repository.buscarAluno(matricula) != null) {
      throw new IllegalArgumentException("Matrícula já cadastrada.");
    }

    validarLogin(login);

    Curso curso = repository.buscarCurso(codigoCurso);

    if (curso == null) {
      throw new IllegalArgumentException("Curso não encontrado.");
    }

    Aluno aluno = new Aluno(nome, matricula, curso, login, senha);

    repository.salvarAluno(aluno);
  }

  // Cadastro de professor
  public void cadastrarProfessor(
    String nome,
    String especialidade,
    String registro,
    String login,
    String senha
  ) {
    exigirAdministrador();

    if (repository.buscarProfessor(registro) != null) {
      throw new IllegalArgumentException("Registro já cadastrado.");
    }

    validarLogin(login);

    Professor professor = new Professor(
      nome,
      especialidade,
      registro,
      login,
      senha
    );

    repository.salvarProfessor(professor);
  }

  // Criação de turma
  public void criarTurma(
    String codigo,
    String registroProfessor,
    String codigoCurso
  ) {
    exigirAdministrador();

    if (repository.buscarTurma(codigo) != null) {
      throw new IllegalArgumentException("Código de turma já cadastrado.");
    }

    Professor professor = repository.buscarProfessor(registroProfessor);

    Curso curso = repository.buscarCurso(codigoCurso);

    if (professor == null) {
      throw new IllegalArgumentException("Professor não encontrado.");
    }

    if (curso == null) {
      throw new IllegalArgumentException("Curso não encontrado.");
    }

    Turma turma = new Turma(codigo, professor, curso);

    repository.salvarTurma(turma);
  }

  // Localiza uma turma
  private Turma localizarTurma(String codigoTurma) {
    Turma turma = repository.buscarTurma(codigoTurma);

    if (turma == null) {
      throw new IllegalArgumentException("Turma não encontrada.");
    }

    return turma;
  }

  // Matrícula de aluno em uma turma
  public void matricularAluno(String codigoTurma, String matricula) {
    exigirAdministrador();

    Turma turma = localizarTurma(codigoTurma);

    Aluno aluno = repository.buscarAluno(matricula);

    if (aluno == null) {
      throw new IllegalArgumentException("Aluno não encontrado.");
    }

    turma.adicionarAluno(aluno);
  }

  // Remove um aluno da turma
  public void removerAlunoDaTurma(String codigoTurma, String matricula) {
    exigirAdministrador();

    Turma turma = localizarTurma(codigoTurma);

    turma.removerAluno(matricula);
  }

  // Registro de avaliação
  public void registrarAvaliacao(
    String codigoTurma,
    String matricula,
    String descricao,
    double nota
  ) {
    Turma turma = localizarTurma(codigoTurma);

    exigirAcessoTurma(turma);

    if (!turma.possuiAluno(matricula)) {
      throw new IllegalArgumentException("Aluno não matriculado nesta turma.");
    }

    Avaliacao avaliacao = new Avaliacao(descricao);

    avaliacao.atribuirNota(nota);

    turma.registrarAvaliacao(matricula, avaliacao);
  }

  // Consulta de alunos
  public List<Aluno> listarAlunos() {
    exigirAdministrador();

    return repository.listarAlunos();
  }

  // Consulta de professores
  public List<Professor> listarProfessores() {
    exigirAdministrador();

    return repository.listarProfessores();
  }

  // Consulta de cursos
  public List<Curso> listarCursos() {
    exigirAdministrador();

    return repository.listarCursos();
  }

  // Consulta de turmas pelo administrador
  public List<Turma> listarTurmas() {
    exigirAdministrador();

    return repository.listarTurmas();
  }

  // Reúne todas as entidades que geram relatórios
  public List<Relatorio> listarTodosRelatorios() {
    exigirAdministrador();

    List<Relatorio> relatorios = new ArrayList<>();

    relatorios.addAll(repository.listarAlunos());
    relatorios.addAll(repository.listarProfessores());
    relatorios.addAll(repository.listarCursos());

    return relatorios;
  }

  // Exibe turmas e avaliações autorizadas
  public void exibirTurmasEAvaliacoes() {
    if (
      !(usuarioLogado instanceof Administrador) &&
      !(usuarioLogado instanceof Professor)
    ) {
      throw new IllegalArgumentException("Acesso não autorizado.");
    }

    boolean encontrou = false;

    for (Turma turma : repository.listarTurmas()) {
      boolean permitido = usuarioLogado instanceof Administrador;

      if (usuarioLogado instanceof Professor) {
        Professor professor = (Professor) usuarioLogado;

        permitido = turma
          .getProfessor()
          .getRegistro()
          .equals(professor.getRegistro());
      }

      if (permitido) {
        encontrou = true;

        System.out.println("\n--- RESUMO DA TURMA ---");
        turma.exibirResumo();

        System.out.println("\n--- AVALIAÇÕES ---");
        turma.exibirAvaliacoes();

        System.out.println("------------------------------------");
      }
    }

    if (!encontrou) {
      System.out.println("Nenhuma turma disponível.");
    }
  }

  // Consulta das próprias avaliações pelo aluno
  public void exibirMinhasAvaliacoes() {
    if (!(usuarioLogado instanceof Aluno)) {
      throw new IllegalArgumentException("Acesso não autorizado.");
    }

    Aluno aluno = (Aluno) usuarioLogado;

    boolean encontrou = false;

    for (Turma turma : repository.listarTurmas()) {
      if (turma.possuiAluno(aluno.getMatricula())) {
        encontrou = true;

        System.out.println("\nTurma: " + turma.getCodigo());
        System.out.println("Curso: " + turma.getCurso().getNome());

        turma.exibirAvaliacoesAluno(aluno.getMatricula());
      }
    }

    if (!encontrou) {
      System.out.println("Você não está matriculado em nenhuma turma.");
    }
  }

  // Carregamento dos dados iniciais
  public void carregarDadosExemplo() {
    if (!repository.listarAdministradores().isEmpty()) {
      throw new IllegalArgumentException(
        "Os dados iniciais já foram carregados."
      );
    }

    Administrador administrador = new Administrador(
      "Carlos Oliveira",
      "admin",
      "admin123"
    );

    repository.salvarAdministrador(administrador);

    // Sessão administrativa temporária para inicialização
    usuarioLogado = administrador;

    try {
      // Cursos
      cadastrarCurso(
        new CursoPresencial(
          "Análise e Desenvolvimento de Sistemas",
          "ADS001",
          2400,
          "Sala 101"
        )
      );

      cadastrarCurso(new CursoEAD("Banco de Dados", "BD001", 2000, "Moodle"));

      // Alunos
      cadastrarAluno("Lucas Almeida", "2026001", "ADS001", "lucas", "aluno123");

      cadastrarAluno("Ana Souza", "2026002", "ADS001", "ana", "ana123");

      cadastrarAluno("Pedro Santos", "2026003", "BD001", "pedro", "pedro123");

      // Professores
      cadastrarProfessor(
        "Mariana Costa",
        "Programação Java",
        "PROF001",
        "mariana",
        "professor123"
      );

      cadastrarProfessor(
        "Ricardo Silva",
        "Banco de Dados",
        "PROF002",
        "ricardo",
        "ricardo123"
      );

      // Turmas
      criarTurma("TURMA001", "PROF001", "ADS001");
      criarTurma("TURMA002", "PROF002", "BD001");

      // Matrículas
      matricularAluno("TURMA001", "2026001");
      matricularAluno("TURMA001", "2026002");
      matricularAluno("TURMA002", "2026003");

      // Avaliações
      registrarAvaliacao("TURMA001", "2026001", "Prova 1", 8.5);

      registrarAvaliacao("TURMA001", "2026002", "Prova 1", 9.0);

      registrarAvaliacao("TURMA002", "2026003", "Prova 1", 7.5);
    } finally {
      // Exige uma nova autenticação após a inicialização
      sair();
    }
  }
}
