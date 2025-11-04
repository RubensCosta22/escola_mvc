package model;

public class Professor {

    private int idProfessor;
    private String nmDisciplina;
    private String dsPeriodo;
    private int idCPF;

    public int getIdProfessor() {
        return idProfessor;
    }

    public void setIdProfessor(int idProfessor) {
        this.idProfessor = idProfessor;
    }

    public String getNmDisciplina() {
        return nmDisciplina;
    }

    public void setNmDisciplina(String nmDisciplina) {
        this.nmDisciplina = nmDisciplina;
    }

    public String getDsPeriodo() {
        return dsPeriodo;
    }

    public void setDsPeriodo(String dsPeriodo) {
        this.dsPeriodo = dsPeriodo;
    }

    public int getIdCPF() {
        return idCPF;
    }

    public void setIdCPF(int idCPF) {
        this.idCPF = idCPF;
    }
}
