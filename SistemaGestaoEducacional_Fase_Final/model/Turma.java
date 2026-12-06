package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Turma {

  private String codigo;
  private Professor professor;
  private Curso curso;
  private List<Aluno> listaAlunos;
  private Map<String, List<Avaliacao>> avaliacoes;

  // Construtor
  public Turma(String codigo, Professor professor, Curso curso) {
    if (codigo == null || codigo.trim().isEmpty()) {
      throw new IllegalArgumentException("O código da turma é obrigatório.");
    }

    if (professor == null) {
      throw new IllegalArgumentException("O professor deve ser informado.");
    }

    if (curso == null) {
      throw new IllegalArgumentException("O curso deve ser informado.");
    }

    this.codigo = codigo;
    this.professor = professor;
    this.curso = curso;
    this.listaAlunos = new ArrayList<>();
    this.avaliacoes = new HashMap<>();
  }

  // Métodos de acesso
  public String getCodigo() {
    return codigo;
  }

  public Professor getProfessor() {
    return professor;
  }

  public Curso getCurso() {
    return curso;
  }

  public int getQuantidadeAlunos() {
    return listaAlunos.size();
  }

  // Verifica se o aluno está matriculado na turma
  public boolean possuiAluno(String matricula) {
    return avaliacoes.containsKey(matricula);
  }

  // Adiciona um aluno à turma
  public void adicionarAluno(Aluno aluno) {
    if (aluno == null) {
      throw new IllegalArgumentException("Aluno inválido.");
    }

    if (!aluno.getCurso().getCodigo().equals(curso.getCodigo())) {
      throw new IllegalArgumentException("O aluno pertence a outro curso.");
    }

    if (possuiAluno(aluno.getMatricula())) {
      throw new IllegalArgumentException(
        "O aluno já está matriculado nesta turma."
      );
    }

    listaAlunos.add(aluno);

    avaliacoes.put(aluno.getMatricula(), new ArrayList<>());

    System.out.println("Aluno adicionado: " + aluno.getNome());
  }

  // Remove um aluno da turma
  public void removerAluno(String matricula) {
    for (int i = 0; i < listaAlunos.size(); i++) {
      Aluno aluno = listaAlunos.get(i);

      if (aluno.getMatricula().equals(matricula)) {
        listaAlunos.remove(i);
        avaliacoes.remove(matricula);

        System.out.println("Aluno removido: " + aluno.getNome());
        return;
      }
    }

    throw new IllegalArgumentException("Aluno não encontrado na turma.");
  }

  // Registra uma avaliação
  public void registrarAvaliacao(String matricula, Avaliacao avaliacao) {
    if (!possuiAluno(matricula)) {
      throw new IllegalArgumentException("Aluno não matriculado nesta turma.");
    }

    if (avaliacao == null) {
      throw new IllegalArgumentException("Avaliação inválida.");
    }

    avaliacoes.get(matricula).add(avaliacao);

    System.out.println("Avaliação registrada para a matrícula: " + matricula);
  }

  // Exibe as avaliações de um aluno específico
  public void exibirAvaliacoesAluno(String matricula) {
    if (!possuiAluno(matricula)) {
      throw new IllegalArgumentException("Aluno não matriculado nesta turma.");
    }

    for (Aluno aluno : listaAlunos) {
      if (aluno.getMatricula().equals(matricula)) {
        System.out.println("\nAluno: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());

        List<Avaliacao> lista = avaliacoes.get(matricula);

        if (lista.isEmpty()) {
          System.out.println("Nenhuma avaliação registrada.");
        } else {
          double soma = 0;

          for (Avaliacao avaliacao : lista) {
            avaliacao.exibirDados();
            soma += avaliacao.getNota();
          }

          double media = soma / lista.size();

          System.out.printf("Média das avaliações: %.2f%n", media);
        }

        return;
      }
    }
  }

  // Exibe todas as avaliações da turma
  public void exibirAvaliacoes() {
    System.out.println("Turma: " + codigo);

    if (listaAlunos.isEmpty()) {
      System.out.println("Nenhum aluno matriculado.");
      return;
    }

    for (Aluno aluno : listaAlunos) {
      exibirAvaliacoesAluno(aluno.getMatricula());
    }
  }

  // Exibe o resumo da turma
  public void exibirResumo() {
    System.out.println("Código da turma: " + codigo);
    System.out.println("Professor: " + professor.getNome());
    System.out.println("Curso: " + curso.getNome());
    System.out.println("Quantidade de alunos: " + listaAlunos.size());

    System.out.println("Alunos matriculados:");

    if (listaAlunos.isEmpty()) {
      System.out.println("Nenhum aluno matriculado.");
    } else {
      for (Aluno aluno : listaAlunos) {
        System.out.println(
          "- " + aluno.getNome() + " | Matrícula: " + aluno.getMatricula()
        );
      }
    }
  }
}
