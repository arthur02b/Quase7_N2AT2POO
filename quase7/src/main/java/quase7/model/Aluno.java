package quase7.model;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Pessoa implements Exibivel {
    private String matricula;
    private String curso;
    private int semestre;
    private List<Disciplina> disciplinas;

    public Aluno(String nome, String email, String matricula, String curso, int semestre) {
        super(nome, email);
        this.matricula = matricula;
        this.curso = curso;
        this.semestre = semestre;
        this.disciplinas = new ArrayList<>();
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public List<Disciplina> getDisciplinas() {
        return disciplinas;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Nome: " + getNome());
        System.out.println("Email: " + getEmail());
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso: " + curso);
        System.out.println("Semestre: " + semestre + "º");
    }
}