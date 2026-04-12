package exercicioCinema.application;

import exercicioCinema.entities.Filme;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Filme filme = new Filme();

        System.out.println("Digite o nome do filme: ");
        filme.nomeFilme = sc.nextLine();
        filme.capacidadeFilme = 30;

        System.out.println("Digite quantos ingressos deseja comprar: ");
        int qntVendida = sc.nextInt();
        filme.venderIngresso(qntVendida);
        filme.status();

        sc.close();
    }
}
