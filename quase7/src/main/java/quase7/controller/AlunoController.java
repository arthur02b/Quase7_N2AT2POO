package quase7.controller;

import quase7.dao.AlunoDao;
import quase7.model.Aluno;
import quase7.model.Disciplina;
import quase7.model.Nota;
import quase7.service.DisciplinaService;

public class AlunoController {

    private Aluno aluno;
    private AlunoDao alunoDao;
    private DisciplinaService disciplinaService;

    public AlunoController() {
        this.alunoDao = new AlunoDao();
        this.disciplinaService = new DisciplinaService();
        this.aluno = alunoDao.carregar();
    }

    public boolean autenticar(String matricula) {
        if (aluno == null) return false;
        return aluno.getMatricula().equals(matricula);
    }

    public boolean matriculaJaExiste(String matricula) {
        if (aluno == null) return false;
        return aluno.getMatricula().equals(matricula);
    }

    public boolean alunoExiste() {
        return aluno != null;
    }

    public void cadastrarAluno(String nome, String email, String matricula, String curso, int semestre) {
        this.aluno = new Aluno(nome, email, matricula, curso, semestre);
        alunoDao.salvar(aluno);
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void adicionarDisciplina(String nome) {
        aluno.getDisciplinas().add(new Disciplina(nome));
        alunoDao.salvar(aluno);
    }

    public void editarDisciplina(int indice, String novoNome) {
        aluno.getDisciplinas().get(indice).setNome(novoNome);
        alunoDao.salvar(aluno);
    }

    public void excluirDisciplina(int indice) {
        aluno.getDisciplinas().remove(indice);
        alunoDao.salvar(aluno);
    }

    public void adicionarNota(int indiceDisciplina, String descricao, double valor) {
        Disciplina disciplina = aluno.getDisciplinas().get(indiceDisciplina);
        disciplina.adicionarNota(new Nota(descricao, valor));
        alunoDao.salvar(aluno);
    }

    public void editarNota(int indiceDisciplina, int indiceNota, String novaDescricao, double novoValor) {
        Disciplina disciplina = aluno.getDisciplinas().get(indiceDisciplina);
        Nota nota = disciplina.getNotas().get(indiceNota);
        nota.setDescricao(novaDescricao);
        nota.setValor(novoValor);
        alunoDao.salvar(aluno);
    }

    public void excluirNota(int indiceDisciplina, int indiceNota) {
        Disciplina disciplina = aluno.getDisciplinas().get(indiceDisciplina);
        disciplina.getNotas().remove(indiceNota);
        alunoDao.salvar(aluno);
    }

    public void exibirDisciplinas() {
        if (aluno.getDisciplinas().isEmpty()) {
            System.out.println("Nenhuma disciplina cadastrada.");
            return;
        }
        for (int i = 0; i < aluno.getDisciplinas().size(); i++) {
            Disciplina d = aluno.getDisciplinas().get(i);
            System.out.println("[" + i + "] " + d.getNome());
        }
    }

    public void exibirNotas(int indiceDisciplina) {
        Disciplina disciplina = aluno.getDisciplinas().get(indiceDisciplina);
        System.out.println("\nDisciplina: " + disciplina.getNome());
        for (int i = 0; i < disciplina.getNotas().size(); i++) {
            Nota nota = disciplina.getNotas().get(i);
            System.out.println("[" + i + "] " + nota.getDescricao() + ": " + nota.getValor());
        }
        System.out.printf("Total atual: %.2f%n", disciplinaService.calcularTotal(disciplina));
        System.out.printf("Falta para o 7: %.2f%n", disciplinaService.quantoFaltaParaSete(disciplina));
        System.out.println("Situação: " + (disciplinaService.estaAprovado(disciplina) ? "Aprovado" : "Reprovado"));
    }
}