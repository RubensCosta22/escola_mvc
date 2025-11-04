package model;

import java.util.Date;

public class Aluno {

    private int idMatricula;
    private String nmNome;
    private int nrRG;
    private String dsSexo;
    private Date dtNasc;
    private String nmEndereco;
    private int nrSemestre;
    private String dsStatusAluno;
    private int idProfessor;
    private int idTurma;

    // Getters e Setters
    public int getIdMatricula() {
        return idMatricula;
    }

    public void setIdMatricula(int idMatricula) {
        this.idMatricula = idMatricula;
    }

    public String getNmNome() {
        return nmNome;
    }

    public void setNmNome(String nmNome) {
        this.nmNome = nmNome;
    }

    public int getNrRG() {
        return nrRG;
    }

    public void setNrRG(int nrRG) {
        this.nrRG = nrRG;
    }

    public String getDsSexo() {
        return dsSexo;
    }

    public void setDsSexo(String dsSexo) {
        this.dsSexo = dsSexo;
    }

    public Date getDtNasc() {
        return dtNasc;
    }

    public void setDtNasc(Date dtNasc) {
        this.dtNasc = dtNasc;
    }

    public String getNmEndereco() {
        return nmEndereco;
    }

    public void setNmEndereco(String nmEndereco) {
        this.nmEndereco = nmEndereco;
    }

    public int getNrSemestre() {
        return nrSemestre;
    }

    public void setNrSemestre(int nrSemestre) {
        this.nrSemestre = nrSemestre;
    }

    public String getDsStatusAluno() {
        return dsStatusAluno;
    }

    public void setDsStatusAluno(String dsStatusAluno) {
        this.dsStatusAluno = dsStatusAluno;
    }

    public int getIdProfessor() {
        return idProfessor;
    }

    public void setIdProfessor(int idProfessor) {
        this.idProfessor = idProfessor;
    }

    public int getIdTurma() {
        return idTurma;
    }

    public void setIdTurma(int idTurma) {
        this.idTurma = idTurma;
    }
}
