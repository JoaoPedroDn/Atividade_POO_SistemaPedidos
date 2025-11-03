package Poo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@RestController
public class SistemaPedidos {

    public static void main(String[] args) {
        SpringApplication.run(SistemaPedidos.class, args);
    }

    @GetMapping("/ola")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Olá %s!", name);
    }

    @GetMapping("/produtos")
    public List<Produto> produtos() {
        List<Produto> produtos = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream("/produtos.csv")))) {

            String linha = bufferedReader.readLine(); // lê o cabeçalho

            while ((linha = bufferedReader.readLine()) != null) {
                String[] colunas = linha.split(",");

                // converte id para int (remove letras como "PROD")
                int id = Integer.parseInt(colunas[0].replaceAll("[^0-9]", ""));
                String nome = colunas[1];
                double preco = Double.parseDouble(colunas[2]);
                String descricao = colunas[3];
                int estoque = Integer.parseInt(colunas[4]);

                produtos.add(new Produto(id, nome, preco, descricao, estoque));
            }

        } catch (IOException | NullPointerException e) {
            e.printStackTrace();
        }

        return produtos;
    }
}
