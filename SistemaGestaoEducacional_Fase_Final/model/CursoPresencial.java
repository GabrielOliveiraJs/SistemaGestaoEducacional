package model;

public class CursoPresencial extends Curso {

  private String salaAula;

  // Construtor
  public CursoPresencial(
    String nome,
    String codigo,
    int cargaHoraria,
    String salaAula
  ) {
    super(nome, codigo, cargaHoraria);
    if (salaAula == null || salaAula.trim().isEmpty()) {
      throw new IllegalArgumentException("A sala de aula é obrigatória.");
    }

    this.salaAula = salaAula;
  }

  // Método de acesso
  public String getSalaAula() {
    return salaAula;
  }

  // Sobrescrita do método da superclasse
  @Override
  public void detalharCurso() {
    super.detalharCurso();

    System.out.println("Modalidade: Presencial");
    System.out.println("Sala de aula: " + salaAula);
  }
}
