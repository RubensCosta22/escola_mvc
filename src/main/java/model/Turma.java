package model;

public class Turma {

    private int idTurma;
    private String nmTurma;
    private String nmCurso;
    private String dsPeriodo;
    private int nrSemestre;
    private int idProfessor;

    public int getIdTurma() {
        return idTurma;
    }

    public void setIdTurma(int idTurma) {
        this.idTurma = idTurma;
    }

    public String getNmTurma() {
        return nmTurma;
    }

    public void setNmTurma(String nmTurma) {
        this.nmTurma = nmTurma;
    }

    public String getNmCurso() {
        return nmCurso;
    }

    public void setNmCurso(String nmCurso) {
        this.nmCurso = nmCurso;
    }

    public String getDsPeriodo() {
        return dsPeriodo;
    }

    public void setDsPeriodo(String dsPeriodo) {
        this.dsPeriodo = dsPeriodo;
    }

    public int getNrSemestre() {
        return nrSemestre;
    }

    public void setNrSemestre(int nrSemestre) {
        this.nrSemestre = nrSemestre;
    }

    public int getIdProfessor() {
        return idProfessor;
    }

    public void setIdProfessor(int idProfessor) {
        this.idProfessor = idProfessor;
    }
}
