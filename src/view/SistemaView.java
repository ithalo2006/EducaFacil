package view;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class SistemaView extends JFrame {

    private JTextArea areaAlunos;
    private JTextArea areaCursos;

    private ArrayList<String> alunos = new ArrayList<>();
    private ArrayList<String> cursos = new ArrayList<>();

    public SistemaView() {
        setTitle("Sistema Educa Fácil");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(235, 242, 250));

        carregarDados();

        JLabel titulo = new JLabel("EDUCA FÁCIL");
        titulo.setBounds(340, 20, 300, 40);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(30, 80, 140));
        add(titulo);

        JButton btnAluno = new JButton("Cadastrar Aluno");
        btnAluno.setBounds(70, 90, 180, 40);
        btnAluno.setBackground(new Color(70,130,180));
        btnAluno.setForeground(Color.WHITE);
        add(btnAluno);

        JButton btnExcluirAluno = new JButton("Excluir Aluno");
        btnExcluirAluno.setBounds(270, 90, 180, 40);
        btnExcluirAluno.setBackground(new Color(220,20,60));
        btnExcluirAluno.setForeground(Color.WHITE);
        add(btnExcluirAluno);

        JButton btnCurso = new JButton("Cadastrar Curso");
        btnCurso.setBounds(480, 90, 180, 40);
        btnCurso.setBackground(new Color(46,139,87));
        btnCurso.setForeground(Color.WHITE);
        add(btnCurso);

        JButton btnExcluirCurso = new JButton("Excluir Curso");
        btnExcluirCurso.setBounds(680, 90, 180, 40);
        btnExcluirCurso.setBackground(new Color(220,20,60));
        btnExcluirCurso.setForeground(Color.WHITE);
        add(btnExcluirCurso);

        JLabel lblAlunos = new JLabel("ALUNOS");
        lblAlunos.setBounds(70, 150, 200, 25);
        lblAlunos.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblAlunos);

        areaAlunos = new JTextArea();
        areaAlunos.setEditable(false);
        areaAlunos.setFont(new Font("Arial", Font.PLAIN, 13));
        JScrollPane scrollAlunos = new JScrollPane(areaAlunos);
        scrollAlunos.setBounds(70, 180, 350, 260);
        add(scrollAlunos);

        JLabel lblCursos = new JLabel("CURSOS");
        lblCursos.setBounds(480, 150, 200, 25);
        lblCursos.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblCursos);

        areaCursos = new JTextArea();
        areaCursos.setEditable(false);
        areaCursos.setFont(new Font("Arial", Font.PLAIN, 13));
        JScrollPane scrollCursos = new JScrollPane(areaCursos);
        scrollCursos.setBounds(480, 180, 350, 260);
        add(scrollCursos);

        btnAluno.addActionListener(e -> cadastrarAluno());
        btnCurso.addActionListener(e -> cadastrarCurso());
        btnExcluirAluno.addActionListener(e -> excluirAluno());
        btnExcluirCurso.addActionListener(e -> excluirCurso());

        atualizarAlunos();
        atualizarCursos();

        setVisible(true);
    }

    private void cadastrarAluno() {
        String nome = JOptionPane.showInputDialog(this, "Nome do aluno:");
        String idade = JOptionPane.showInputDialog(this, "Idade do aluno:");
        String email = JOptionPane.showInputDialog(this, "Email do aluno:");

        String aluno = "Nome: " + nome + "\nIdade: " + idade + "\nEmail: " + email;

        alunos.add(aluno);
        salvarDados();
        atualizarAlunos();
    }

    private void cadastrarCurso() {
        String nome = JOptionPane.showInputDialog(this, "Nome do curso:");
        String carga = JOptionPane.showInputDialog(this, "Carga horária:");

        String curso = "Curso: " + nome + "\nCarga Horária: " + carga + " horas";

        cursos.add(curso);
        salvarDados();
        atualizarCursos();
    }

    private void excluirAluno() {
        if (alunos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não existem alunos cadastrados.");
            return;
        }

        String indiceTexto = JOptionPane.showInputDialog(this, "Digite o número do aluno para excluir:");

        try {
            int indice = Integer.parseInt(indiceTexto);
            alunos.remove(indice - 1);
            salvarDados();
            atualizarAlunos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Número inválido.");
        }
    }

    private void excluirCurso() {
        if (cursos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não existem cursos cadastrados.");
            return;
        }

        String indiceTexto = JOptionPane.showInputDialog(this, "Digite o número do curso para excluir:");

        try {
            int indice = Integer.parseInt(indiceTexto);
            cursos.remove(indice - 1);
            salvarDados();
            atualizarCursos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Número inválido.");
        }
    }

    private void atualizarAlunos() {
        areaAlunos.setText("");

        for (int i = 0; i < alunos.size(); i++) {
            areaAlunos.append((i + 1) + ".\n" + alunos.get(i) + "\n----------------------\n");
        }
    }

    private void atualizarCursos() {
        areaCursos.setText("");

        for (int i = 0; i < cursos.size(); i++) {
            areaCursos.append((i + 1) + ".\n" + cursos.get(i) + "\n----------------------\n");
        }
    }

    private void salvarDados() {
        try {
            BufferedWriter writerAlunos = new BufferedWriter(new FileWriter("alunos.txt"));
            for (String aluno : alunos) {
                writerAlunos.write(aluno.replace("\n", "|"));
                writerAlunos.newLine();
            }
            writerAlunos.close();

            BufferedWriter writerCursos = new BufferedWriter(new FileWriter("cursos.txt"));
            for (String curso : cursos) {
                writerCursos.write(curso.replace("\n", "|"));
                writerCursos.newLine();
            }
            writerCursos.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar os dados.");
        }
    }

    private void carregarDados() {
        try {
            File arquivoAlunos = new File("alunos.txt");

            if (arquivoAlunos.exists()) {
                BufferedReader readerAlunos = new BufferedReader(new FileReader("alunos.txt"));
                String linha;

                while ((linha = readerAlunos.readLine()) != null) {
                    alunos.add(linha.replace("|", "\n"));
                }

                readerAlunos.close();
            }

            File arquivoCursos = new File("cursos.txt");

            if (arquivoCursos.exists()) {
                BufferedReader readerCursos = new BufferedReader(new FileReader("cursos.txt"));
                String linha;

                while ((linha = readerCursos.readLine()) != null) {
                    cursos.add(linha.replace("|", "\n"));
                }

                readerCursos.close();
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar os dados.");
        }
    }
}