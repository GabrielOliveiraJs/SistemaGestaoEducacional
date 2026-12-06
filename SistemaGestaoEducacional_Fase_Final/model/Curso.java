package model;

public class Curso implements Relatorio {

  private String nome;
  private String codigo;
  private int cargaHoraria;

  // Construtor
  public Curso(String nome, String codigo, int cargaHoraria) {
    if (nome == null || nome.trim().isEmpty()) {
      throw new IllegalArgumentException("O nome do curso é obrigatório.");
    }

    if (codigo == null || codigo.trim().isEmpty()) {
      throw new IllegalArgumentException("O código do curso é obrigatório.");
    }

    if (cargaHoraria <= 0) {
      throw new IllegalArgumentException(
        "A carga horária deve ser maior que zero."
      );
    }

    this.nome = nome;
    this.codigo = codigo;
    this.cargaHoraria = cargaHoraria;
  }

  // Métodos de acesso
  public String getNome() {
    return nome;
  }

  public String getCodigo() {
    return codigo;
  }

  public int getCargaHoraria() {
    return cargaHoraria;
  }

  // Exibe os dados do curso
  public void exibirDados() {
    System.out.println("Nome: " + nome);
    System.out.println("Código: " + codigo);
    System.out.println("Carga horária: " + cargaHoraria + " horas");
  }

  // Método sobrescrito pelas subclasses
  public void detalharCurso() {
    exibirDados();
  }

  // Implementação da interface de relatório
  @Override
  public void gerarRelatorio() {
    System.out.println("--- RELATÓRIO DE CURSO ---");

    detalharCurso();
  }
}
