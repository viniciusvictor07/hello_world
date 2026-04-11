package secao5;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o tipo do cliente (0 = normal, 1 = vip): ");
        int tipoCLiente = sc.nextInt();
        System.out.println("Digite o valor do pedido: ");
        double valorInicial = sc.nextDouble();
        System.out.println("Digite a distancia em km: ");
        double distanciaKm = sc.nextDouble();
        double valorTotal;
        double frete;

        if (tipoCLiente == 1 || valorInicial > 150.0) {
            frete = 0.0;
        } else {
            if (distanciaKm < 5) {
                frete = 10.0;
            } else {
                frete = 20.0;
            }
        }
        valorTotal = valorInicial + frete;
        System.out.printf("Valor total: R$ %.2f\n", valorTotal);
        sc.close();
    }
}
