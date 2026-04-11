package secao5;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a idade: ");
        int idade = sc.nextInt();
        double valorBase = 30.0;
        double ingresso;

        if (idade < 12) {
            ingresso = valorBase * 0.5;
        } else if (idade >= 60) {
            ingresso = valorBase * 0.6;
        } else {
            ingresso = valorBase;
        }
        System.out.printf("Ingresso = R$ %.2f\n", ingresso);
        sc.close();
    }
}
