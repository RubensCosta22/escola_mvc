package model;

public class Nota {

    private int idNota;
    private double nrNota;
    private int nrSemestre;
    private int idProfessor;
    private int idMatricula;

    public int getIdNota() {
        return idNota;
    }

    public void setIdNota(int idNota) {
        this.idNota = idNota;
    }

    public double getNrNota() {
        return nrNota;
    }

    public void setNrNota(double nrNota) {
        this.nrNota = nrNota;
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

    public int getIdMatricula() {
        return idMatricula;
    }

    public void setIdMatricula(int idMatricula) {
        this.idMatricula = idMatricula;
    }
}
