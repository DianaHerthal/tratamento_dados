package br.edu.utfpr.td.tsi.model;

public class Aluno {
    private String nome;
    private String curso;
    private String email;

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }

    public String getEmail() {
        return email;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
