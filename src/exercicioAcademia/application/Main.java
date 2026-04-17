package exercicioAcademia.application;

import exercicioAcademia.entities.Aluno;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Aluno aluno1 = new Aluno();
        System.out.println("Digite o nome do primeiro aluno: ");
        aluno1.nome = sc.nextLine();
        System.out.println("Digite o peso do primeiro aluno: ");
        aluno1.peso = sc.nextDouble();
        sc.nextLine();

        aluno1.matricularAluno();
        aluno1.exibirDadosAluno();

        System.out.printf("%s deve pagar R$ %.2f de mensalidade!%n", aluno1.nome, aluno1.calcularMensalidade());
        System.out.printf("Total de alunos: %d%n", Aluno.totalAlunos);

        Aluno aluno2 = new Aluno();
        System.out.println("Digite o nome do segundo aluno: ");
        aluno2.nome = sc.nextLine();
        System.out.println("Digite o peso do segundo aluno: ");
        aluno2.peso = sc.nextDouble();
        sc.nextLine();

        aluno2.matricularAluno();
        aluno2.exibirDadosAluno();

        System.out.printf("%s deve pagar R$ %.2f de mensalidade!%n", aluno2.nome, aluno2.calcularMensalidade());
        System.out.printf("Total de alunos: %d%n", Aluno.totalAlunos);
        sc.close();
    }
}
