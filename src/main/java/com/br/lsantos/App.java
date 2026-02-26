/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.br.lsantos;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author levis
 */
public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Pessoa> pessoas = new ArrayList<>();

        System.out.println("Digite no formato: Nome, Sexo");
        System.out.println("Digite 0 para encerrar");

        while (true) {
            String entrada = scanner.nextLine();

            if (entrada.equals("0")) {
                break;
            }

            String[] dados = entrada.split(",");

            if (dados.length != 2) {
                System.out.println("Formato inválido.");
                continue;
            }

            pessoas.add(new Pessoa(dados[0].trim(), dados[1].trim()));
        }

        List<Pessoa> mulheres = PessoaService.filtrarMulheres(pessoas);

        System.out.println("\nMulheres cadastradas:");
        mulheres.forEach(p -> System.out.println(p.getNome()));

        scanner.close();
    }
}
