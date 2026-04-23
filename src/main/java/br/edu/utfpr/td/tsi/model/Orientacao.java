package br.edu.utfpr.td.tsi.model;

public class Orientacao {
    private String id;
    private Aluno aluno;
    private Trabalho trabalho;
    private String dataDefesa;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Trabalho getTrabalho() {
        return trabalho;
    }

    public String getDataDefesa() {
        return dataDefesa;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void setTrabalho(Trabalho trabalho) {
        this.trabalho = trabalho;
    }

    public void setDataDefesa(String dataDefesa) {
        this.dataDefesa = dataDefesa;
    }
}
