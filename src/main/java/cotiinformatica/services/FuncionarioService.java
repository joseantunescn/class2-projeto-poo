package cotiinformatica.services;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import cotiinformatica.entities.Funcionario;

import java.io.File;
import java.io.PrintWriter;

public class FuncionarioService {

    public void SalvarDados(Funcionario funcionario) {

        try {

            var mapper = new ObjectMapper();

            // configuration regarding the serialization of LocalDate
            mapper.registerModule(new JavaTimeModule());
            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

            var file = new File("funcionarios.json");
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, funcionario);
            System.out.println("Funcionario salvo com sucesso!");


        }
        catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());

        }

    }

}
