package quase7.service;

import quase7.model.Disciplina;
import quase7.model.Nota;

public class DisciplinaService {

    public double calcularTotal(Disciplina disciplina) {
        double soma = 0;
        for (Nota nota : disciplina.getNotas()) {
            soma += nota.getValor();
        }
        return soma;
    }

    public double quantoFaltaParaSete(Disciplina disciplina) {
        double falta = 7.0 - calcularTotal(disciplina);
        return falta > 0 ? falta : 0;
    }

    public boolean estaAprovado(Disciplina disciplina) {
        return calcularTotal(disciplina) >= 7.0;
    }
}