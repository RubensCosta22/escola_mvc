package model;

import java.sql.Date;

public class Funcionario {

    private int idCPF;
    private String nmFuncionario;
    private String dsFuncao;
    private double nrSalario;
    private Date dtEntrada;

    public int getIdCPF() {
        return idCPF;
    }

    public void setIdCPF(int idCPF) {
        this.idCPF = idCPF;
    }

    public String getNmFuncionario() {
        return nmFuncionario;
    }

    public void setNmFuncionario(String nmFuncionario) {
        this.nmFuncionario = nmFuncionario;
    }

    public String getDsFuncao() {
        return dsFuncao;
    }

    public void setDsFuncao(String dsFuncao) {
        this.dsFuncao = dsFuncao;
    }

    public double getNrSalario() {
        return nrSalario;
    }

    public void setNrSalario(double nrSalario) {
        this.nrSalario = nrSalario;
    }

    public Date getDtEntrada() {
        return dtEntrada;
    }

    public void setDtEntrada(Date dtEntrada) {
        this.dtEntrada = dtEntrada;
    }
}
