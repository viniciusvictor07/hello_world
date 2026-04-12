package exercicioSmartwatch.application;

import exercicioSmartwatch.entities.Smartwatch;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int qnt;
        Smartwatch smartwatch = new Smartwatch();

        System.out.println("Digite o modelo do smartwatch: ");
        smartwatch.modelo = sc.nextLine();
        smartwatch.preco = 100.0;
        smartwatch.qntEstoque = 10;

        System.out.println(smartwatch.toString());

        System.out.println("Deseja adicionar quantos itens no estoque?");
        qnt = sc.nextInt();
        smartwatch.adicionarEstoque(qnt);
        System.out.println(smartwatch.toString());

        System.out.println("Deseja remover quantos itens do estoque?");
        qnt = sc.nextInt();
        smartwatch.removerEstoque(qnt);
        System.out.println(smartwatch);
        sc.close();
    }
}
