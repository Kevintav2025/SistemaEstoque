package Produto;

import java.util.Scanner;
import java.util.ArrayList;

public class SistemaEstoque {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Produto> listaProdutos = new ArrayList<>();

        int opcao;

        do {

            System.out.println("=== Sistema de Estoque ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Sair");

            opcao = scanner.nextInt();

            if (opcao == 1) {

                Produto produto = new Produto();

                System.out.println("Nome do Produto:");
                produto.nome = scanner.next();

                System.out.println("Codigo do Produto:");
                produto.codigo = scanner.nextInt();

                System.out.println("Preco do Produto:");
                produto.preco = scanner.nextDouble();

                System.out.println("Quantidade:");
                produto.quantidade = scanner.nextInt();

                listaProdutos.add(produto);

                System.out.println("Produto cadastrado com sucesso!");

            }

            if (opcao == 2) {

                System.out.println("=== LISTA DE PRODUTOS ===");

                for (Produto p : listaProdutos) {

                    System.out.println("Nome: " + p.nome);
                    System.out.println("Codigo: " + p.codigo);
                    System.out.printf("Preco: R$ %.2f\n", p.preco);
                    System.out.println("Quantidade: " + p.quantidade);
                    System.out.println("---------------------");

                }

            }

        } while (opcao != 3);

        System.out.println("Sistema fechado");

    }

}

