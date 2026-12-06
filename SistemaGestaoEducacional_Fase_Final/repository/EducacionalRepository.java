package repository;

import java.util.ArrayList;
import java.util.List;
import model.Administrador;
import model.Aluno;
import model.Curso;
import model.Professor;
import model.Turma;

public class EducacionalRepository {

  private List<Aluno> alunos = new ArrayList<>();
  private List<Professor> professores = new ArrayList<>();
  private List<Curso> cursos = new ArrayList<>();
  private List<Turma> turmas = new ArrayList<>();
  private List<Administrador> administradores = new ArrayList<>();

  // Armazenamento de alunos
  public void salvarAluno(Aluno aluno) {
    alunos.add(aluno);
  }

  // Armazenamento de professores
  public void salvarProfessor(Professor professor) {
    professores.add(professor);
  }

  // Armazenamento de cursos
  public void salvarCurso(Curso curso) {
    cursos.add(curso);
  }

  // Armazenamento de turmas
  public void salvarTurma(Turma turma) {
    turmas.add(turma);
  }

  // Armazenamento de administradores
  public void salvarAdministrador(Administrador administrador) {
    administradores.add(administrador);
  }

  // Consulta dos registros armazenados
  public List<Aluno> listarAlunos() {
    return new ArrayList<>(alunos);
  }

  public List<Professor> listarProfessores() {
    return new ArrayList<>(professores);
  }

  public List<Curso> listarCursos() {
    return new ArrayList<>(cursos);
  }

  public List<Turma> listarTurmas() {
    return new ArrayList<>(turmas);
  }

  public List<Administrador> listarAdministradores() {
    return new ArrayList<>(administradores);
  }

  // Busca de aluno pela matrícula
  public Aluno buscarAluno(String matricula) {
    for (Aluno aluno : alunos) {
      if (aluno.getMatricula().equals(matricula)) {
        return aluno;
      }
    }

    return null;
  }

  // Busca de professor pelo registro
  public Professor buscarProfessor(String registro) {
    for (Professor professor : professores) {
      if (professor.getRegistro().equals(registro)) {
        return professor;
      }
    }

    return null;
  }

  // Busca de curso pelo código
  public Curso buscarCurso(String codigo) {
    for (Curso curso : cursos) {
      if (curso.getCodigo().equals(codigo)) {
        return curso;
      }
    }

    return null;
  }

  // Busca de turma pelo código
  public Turma buscarTurma(String codigo) {
    for (Turma turma : turmas) {
      if (turma.getCodigo().equals(codigo)) {
        return turma;
      }
    }

    return null;
  }
}
