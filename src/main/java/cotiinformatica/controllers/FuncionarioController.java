package cotiinformatica.controllers;

import cotiinformatica.entities.Funcionario;
import cotiinformatica.enums.VinculoProfissionalEnum;
import cotiinformatica.services.FuncionarioService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class FuncionarioController {

    // method to fill out an employee data
    public void cadastrarFuncionario() {

        var funcionario = new Funcionario();
        var scanner = new Scanner(System.in);

        System.out.println("Digite o nome do funcionario: ");
        funcionario.setNome(scanner.nextLine());
        System.out.println("Digite o cpf do funcionario: ");
        funcionario.setCpf(scanner.nextLine());
        System.out.println("Digite o email do funcionario: ");
        funcionario.setEmail(scanner.nextLine());
        System.out.println("Digite a matricula do funcionario: ");
        funcionario.setMatricula(scanner.nextLine());
        System.out.println("Digite o salario do funcionario: ");
        funcionario.setSalario(Double.parseDouble(scanner.nextLine()));
        // funcionario.setSalario(scanner.nextDouble());
        System.out.println("Digite a data de admissao do funcionario (dd/MM/yyyy): ");
        funcionario.setDataAdmissao(LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("Digite o vinculo profissional do funcionario (1.ESTAGIO, 2.TRAINEE, 3.CLT, 4.MEI, 5.PJ): ");
        var vinculo = Integer.parseInt(scanner.nextLine());
        switch(vinculo){
            case 1:
                funcionario.setVinculoProfissional(VinculoProfissionalEnum.ESTAGIO);
                break;
            case 2:
                funcionario.setVinculoProfissional(VinculoProfissionalEnum.TRAINEE);
                break;
            case 3:
                funcionario.setVinculoProfissional(VinculoProfissionalEnum.CLT);
                break;
            case 4:
                funcionario.setVinculoProfissional(VinculoProfissionalEnum.MEI);
                break;
            case 5:
                funcionario.setVinculoProfissional(VinculoProfissionalEnum.PJ);
                break;
            default:
                System.out.println("Vinculo invalido");
                break;

        }

        var funcionarioService = new FuncionarioService();
        funcionarioService.SalvarDados(funcionario);


    }

}
