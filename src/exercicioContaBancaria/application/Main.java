package exercicioContaBancaria.application;

import exercicioContaBancaria.entities.ContaBancaria;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome do usuario: ");
        String nomeUsuario = sc.nextLine();

        System.out.println("Digite a senha do usuario: ");
        String senhaUsuario = sc.nextLine();

        ContaBancaria conta = new ContaBancaria(nomeUsuario, senhaUsuario);

        System.out.println("Digite o valor do deposito: ");
        double valor = sc.nextDouble();
        conta.depositarValor(valor);
        sc.nextLine();

        System.out.println("Deseja alterar a senha? [s/n]");
        String opcao = sc.nextLine().trim().toLowerCase();
        if (opcao.equals("s")) {
            System.out.println("Digite a nova senha: ");
            String novaSenha = sc.nextLine();
            if (novaSenha.length() < 4) {
                System.out.println("Senha invalida, precisa ter no mínimo 4 caracteres!");
            } else {
                conta.setSenhaUsuario(novaSenha);
            }
        }
        System.out.printf("Nome da conta: %s | Saldo: %.2f%n", conta.getNomeUsuario(), conta.getSaldoUsuario());
        sc.close();
    }
}
