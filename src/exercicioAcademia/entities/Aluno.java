package exercicioAcademia.entities;

public class Aluno {
    public String nome;
    public double peso;
    public static int totalAlunos;
    public static double taxaManuntencao = 10.0;

    public void exibirDadosAluno() {
        System.out.printf("Nome: %s | Peso: %.2f KG%n", this.nome, this.peso);
    }

    public double calcularMensalidade() {
        return this.peso * 2 + taxaManuntencao;
    }

    public void matricularAluno() {
        totalAlunos += 1;
    }
}
