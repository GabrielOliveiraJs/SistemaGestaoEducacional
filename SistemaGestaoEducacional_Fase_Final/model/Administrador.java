package model;

public class Administrador extends Usuario implements Autenticacao {

  // Construtor
  public Administrador(String nome, String login, String senha) {
    super(nome, login, senha);
  }

  // Implementação da interface de autenticação
  @Override
  public boolean autenticar(String login, String senha) {
    return validarCredenciais(login, senha);
  }

  // Identificação do perfil
  @Override
  public String getPerfil() {
    return "Administrador";
  }

  // Exibe os dados do administrador
  public void exibirDados() {
    System.out.println("Nome: " + getNome());
    System.out.println("Login: " + getLogin());
    System.out.println("Perfil: " + getPerfil());
  }
}
