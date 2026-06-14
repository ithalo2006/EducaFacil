
package service;

import model.Aluno;
import repository.AlunoRepository;

import java.util.ArrayList;

public class AlunoService {

    private ArrayList<Aluno> alunos;
    private AlunoRepository repository;

    public AlunoService() {
        repository = new AlunoRepository();
        alunos = repository.carregar();
    }

    public void adicionarAluno(String nome, int idade, String email)
            throws Exception {

        if (nome.isEmpty()) {
            throw new Exception("Nome vazio.");
        }

        if (idade <= 0) {
            throw new Exception("Idade inválida.");
        }

        if (!email.contains("@")) {
            throw new Exception("Email inválido.");
        }

        alunos.add(new Aluno(nome, idade, email));

        repository.salvar(alunos);
    }

    public ArrayList<Aluno> listarAlunos() {
        return alunos;
    }

    public void removerAluno(int indice) throws Exception {

        if (indice < 0) {
            throw new Exception("Selecione um aluno.");
        }

        alunos.remove(indice);

        repository.salvar(alunos);
    }
}