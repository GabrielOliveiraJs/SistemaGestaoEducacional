package model;

public abstract class Usuario {

  private String nome;
  private String login;
  private String senha;

  // Construtor
  public Usuario(String nome, String login, String senha) {
    if (nome == null || nome.trim().isEmpty()) {
      throw new IllegalArgumentException("O nome do usuário é obrigatório.");
    }

    if (login == null || login.trim().isEmpty()) {
      throw new IllegalArgumentException("O login é obrigatório.");
    }

    if (senha == null || senha.trim().isEmpty()) {
      throw new IllegalArgumentException("A senha é obrigatória.");
    }

    this.nome = nome;
    this.login = login;
    this.senha = senha;
  }

  // Métodos de acesso
  public String getNome() {
    return nome;
  }

  public String getLogin() {
    return login;
  }

  // Verifica as credenciais do usuário
  protected boolean validarCredenciais(String login, String senha) {
    return this.login.equals(login) && this.senha.equals(senha);
  }

  // Método abstrato para identificar o perfil
  public abstract String getPerfil();
}
