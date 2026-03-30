package main;

import java.util.Scanner;
import modelo.Animal;
import modelo.Cachorro;
import modelo.Gato;
import servico.Abrigo;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Abrigo abrigo = new Abrigo();

        int opcao;

        do {
            System.out.println("\n1 - Cadastrar animal");
            System.out.println("2 - Listar animais");
            System.out.println("3 - Adotar animal");
            System.out.println("4 - Emitir sons");
            System.out.println("5 - Buscar animal");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = sc.nextLine();

                System.out.print("Idade: ");
                int idade = sc.nextInt();
                sc.nextLine();

                System.out.print("Tipo (1-Cachorro, 2-Gato): ");
                int tipo = sc.nextInt();
                sc.nextLine();

                System.out.print("Histórico de saúde: ");
                String historico = sc.nextLine();

                Animal animal;

                if (tipo == 1) {
                    animal = new Cachorro(nome, idade, historico);
                } else {
                    animal = new Gato(nome, idade, historico);
                }

                abrigo.adicionarAnimal(animal);
                System.out.println("Animal cadastrado!");

            } else if (opcao == 2) {
                abrigo.listarAnimais();

            } else if (opcao == 3) {
                System.out.print("Nome do animal: ");
                String nome = sc.nextLine();
                abrigo.adotarAnimal(nome);

            } else if (opcao == 4) {
                abrigo.emitirSons();

            } else if (opcao == 5) {
                System.out.print("Nome do animal: ");
                String nome = sc.nextLine();

                Animal a = abrigo.buscarAnimal(nome);

                if (a != null) {
                    System.out.println(a);
                } else {
                    System.out.println("Animal não encontrado");
                }
            }

        } while (opcao != 0);

        sc.close();
    }
}