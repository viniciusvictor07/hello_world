package exercicioProdutos.application;

import exercicioProdutos.entities.Produto;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Quantos produtos deseja inserir?");
        int n = sc.nextInt();
        sc.nextLine();

        Produto[] listaProdutos = new Produto[n];
        for (int i = 0; i < listaProdutos.length; i++) {
            System.out.printf("Nome do %dº produto: ", i + 1);
            String nome = sc.nextLine();
            System.out.printf("Preço do %dº produto: ", i + 1);
            double preco = sc.nextDouble();
            sc.nextLine();
            listaProdutos[i] = new Produto(nome, preco);
            System.out.println("Produto registrado.");
        }
        Produto.calcularDesconto(listaProdutos);
        Produto.exibirProdutos(listaProdutos);
        sc.close();
    }
}
