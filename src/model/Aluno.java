

package model;

public class Aluno {
    private String nome;
    private int idade;
    private String email;

    public Aluno(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getEmail() {
        return email;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String toFile() {
        return nome + ";" + idade + ";" + email;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Idade: " + idade + " | Email: " + email;
    }
}