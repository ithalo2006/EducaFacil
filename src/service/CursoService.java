
package service;

import model.Curso;
import repository.CursoRepository;

import java.util.ArrayList;

public class CursoService {

    private ArrayList<Curso> cursos;
    private CursoRepository repository;

    public CursoService() {
        repository = new CursoRepository();
        cursos = repository.carregar();
    }

    public void adicionarCurso(String nome, int carga)
            throws Exception {

        if (nome.isEmpty()) {
            throw new Exception("Nome vazio.");
        }

        if (carga <= 0) {
            throw new Exception("Carga horária inválida.");
        }

        cursos.add(new Curso(nome, carga));

        repository.salvar(cursos);
    }

    public ArrayList<Curso> listarCursos() {
        return cursos;
    }

    public void removerCurso(int indice) throws Exception {

        if (indice < 0) {
            throw new Exception("Selecione um curso.");
        }

        cursos.remove(indice);

        repository.salvar(cursos);
    }
}