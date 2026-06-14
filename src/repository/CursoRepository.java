// =========================
// repository/CursoRepository.java
// =========================

package repository;

import model.Curso;
import java.io.*;
import java.util.ArrayList;

public class CursoRepository {

    private final String arquivo = "cursos.txt";

    public void salvar(ArrayList<Curso> cursos) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(arquivo))) {

            for (Curso curso : cursos) {
                writer.write(curso.toFile());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Erro ao salvar.");
        }
    }

    public ArrayList<Curso> carregar() {

        ArrayList<Curso> cursos = new ArrayList<>();

        File file = new File(arquivo);

        if (!file.exists()) {
            return cursos;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = reader.readLine()) != null) {

                String[] dados = linha.split(";");

                cursos.add(new Curso(
                        dados[0],
                        Integer.parseInt(dados[1])
                ));
            }

        } catch (Exception e) {
            System.out.println("Erro ao carregar.");
        }

        return cursos;
    }
}