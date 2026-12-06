package model;

public class Avaliacao {

  private double nota;
  private String descricao;

  // Construtor
  public Avaliacao(String descricao) {
    if (descricao == null || descricao.trim().isEmpty()) {
      throw new IllegalArgumentException(
        "A descrição da avaliação é obrigatória."
      );
    }

    this.descricao = descricao;
  }

  // Métodos de acesso
  public double getNota() {
    return nota;
  }

  public String getDescricao() {
    return descricao;
  }

  // Atribui uma nota com validação
  public void atribuirNota(double valor) {
    if (Double.isNaN(valor) || valor < 0 || valor > 10) {
      throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
    }

    this.nota = valor;
  }

  // Exibe os dados da avaliação
  public void exibirDados() {
    System.out.println("Avaliação: " + descricao);
    System.out.println("Nota: " + nota);
  }
}
