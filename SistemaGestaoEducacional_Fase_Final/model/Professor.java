package model;

public class Professor extends Usuario implements Autenticacao, Relatorio {

  private String especialidade;
  private String registro;

  // Construtor
  public Professor(
    String nome,
    String especialidade,
    String registro,
    String login,
    String senha
  ) {
    super(nome, login, senha);
    if (especialidade == null || especialidade.trim().isEmpty()) {
      throw new IllegalArgumentException("A especialidade é obrigatória.");
    }

    if (registro == null || registro.trim().isEmpty()) {
      throw new IllegalArgumentException("O registro é obrigatório.");
    }

    this.especialidade = especialidade;
    this.registro = registro;
  }

  // Métodos de acesso
  public String getEspecialidade() {
    return especialidade;
  }

  public String getRegistro() {
    return registro;
  }

  // Implementação da interface de autenticação
  @Override
  public boolean autenticar(String login, String senha) {
    return validarCredenciais(login, senha);
  }

  // Identificação do perfil
  @Override
  public String getPerfil() {
    return "Professor";
  }

  // Exibe os dados do professor
  public void exibirDados() {
    System.out.println("Nome: " + getNome());
    System.out.println("Especialidade: " + especialidade);
    System.out.println("Registro: " + registro);
  }

  // Implementação da interface de relatório
  @Override
  public void gerarRelatorio() {
    System.out.println("--- RELATÓRIO DE PROFESSOR ---");

    exibirDados();

    System.out.println("Perfil: " + getPerfil());
  }
}
