package quase7.dao;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import quase7.model.Aluno;

import java.io.*;

public class AlunoDao {

    private static final String ARQUIVO = "aluno.json";
    private Gson gson;

    public AlunoDao() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public void salvar(Aluno aluno) {
        try (Writer writer = new FileWriter(ARQUIVO)) {
            gson.toJson(aluno, writer);
        } catch (IOException e) {
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        }
    }

    public Aluno carregar() {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) {
            return null;
        }
        try (Reader reader = new FileReader(arquivo)) {
            return gson.fromJson(reader, Aluno.class);
        } catch (IOException e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
            return null;
        }
    }
}
