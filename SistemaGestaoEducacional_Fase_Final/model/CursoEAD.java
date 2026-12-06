package model;

public class CursoEAD extends Curso {

  private String plataformaVirtual;

  // Construtor
  public CursoEAD(
    String nome,
    String codigo,
    int cargaHoraria,
    String plataformaVirtual
  ) {
    super(nome, codigo, cargaHoraria);
    if (plataformaVirtual == null || plataformaVirtual.trim().isEmpty()) {
      throw new IllegalArgumentException("A plataforma virtual é obrigatória.");
    }

    this.plataformaVirtual = plataformaVirtual;
  }

  // Método de acesso
  public String getPlataformaVirtual() {
    return plataformaVirtual;
  }

  // Sobrescrita do método da superclasse
  @Override
  public void detalharCurso() {
    super.detalharCurso();

    System.out.println("Modalidade: EAD");
    System.out.println("Plataforma virtual: " + plataformaVirtual);
  }
}
