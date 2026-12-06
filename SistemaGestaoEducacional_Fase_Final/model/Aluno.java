package model;

public class Aluno extends Usuario implements Autenticacao, Relatorio {

  private String matricula;
  private Curso curso;

  // Construtor
  public Aluno(
    String nome,
    String matricula,
    Curso curso,
    String login,
    String senha
  ) {
    super(nome, login, senha);
    if (matricula == null || matricula.trim().isEmpty()) {
      throw new IllegalArgumentException("A matrícula é obrigatória.");
    }

    if (curso == null) {
      throw new IllegalArgumentException("O curso deve ser informado.");
    }

    this.matricula = matricula;
    this.curso = curso;
  }

  // Métodos de acesso
  public String getMatricula() {
    return matricula;
  }

  public Curso getCurso() {
    return curso;
  }

  // Implementação da interface de autenticação
  @Override
  public boolean autenticar(String login, String senha) {
    return validarCredenciais(login, senha);
  }

  // Identificação do perfil
  @Override
  public String getPerfil() {
    return "Aluno";
  }

  // Exibe os dados do aluno
  public void exibirDados() {
    System.out.println("Nome: " + getNome());
    System.out.println("Matrícula: " + matricula);
    System.out.println("Curso: " + curso.getNome());
  }

  // Implementação da interface de relatório
  @Override
  public void gerarRelatorio() {
    System.out.println("--- RELATÓRIO DE ALUNO ---");

    exibirDados();

    System.out.println("Código do curso: " + curso.getCodigo());
    System.out.println("Perfil: " + getPerfil());
  }
}
