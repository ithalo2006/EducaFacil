// =========================
// repository/AlunoRepository.java
// =========================

package repository;

import model.Aluno;
import java.io.*;
import java.util.ArrayList;

public class AlunoRepository {

    private final String arquivo = "alunos.txt";

    public void salvar(ArrayList<Aluno> alunos) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(arquivo))) {

            for (Aluno aluno : alunos) {
                writer.write(aluno.toFile());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Erro ao salvar.");
        }
    }

    public ArrayList<Aluno> carregar() {

        ArrayList<Aluno> alunos = new ArrayList<>();

        File file = new File(arquivo);

        if (!file.exists()) {
            return alunos;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = reader.readLine()) != null) {

                String[] dados = linha.split(";");

                alunos.add(new Aluno(
                        dados[0],
                        Integer.parseInt(dados[1]),
                        dados[2]
                ));
            }

        } catch (Exception e) {
            System.out.println("Erro ao carregar.");
        }

        return alunos;
    }
}