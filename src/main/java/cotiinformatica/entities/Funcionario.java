package cotiinformatica.entities;

import cotiinformatica.enums.VinculoProfissionalEnum;

import java.time.LocalDate;

public class Funcionario extends Pessoa{

    private String matricula;
    private Double salario;
    private LocalDate dataAdmissao;
    private VinculoProfissionalEnum vinculoProfissional;

    public Funcionario(){
        dataAdmissao = LocalDate.now();
    }


    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public void setDataAdmissao(LocalDate dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    public String getMatricula() {
        return matricula;
    }

    public Double getSalario() {
        return salario;
    }

    public LocalDate getDataAdmissao() {
        return dataAdmissao;
    }

    public VinculoProfissionalEnum getVinculoProfissional() {
        return vinculoProfissional;
    }

    public void setVinculoProfissional(VinculoProfissionalEnum vinculoProfissional) {
        this.vinculoProfissional = vinculoProfissional;
    }
}
