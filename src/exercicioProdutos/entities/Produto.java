package exercicioProdutos.entities;

public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public static void calcularDesconto(Produto[] listaProdutos) {
        for (int i = 0; i < listaProdutos.length; i++) {
            double desconto = 0.90;
            if (listaProdutos[i].getPreco() > 100) {
                listaProdutos[i].setPreco(listaProdutos[i].getPreco() * desconto);
            }
        }
    }

    public static void exibirProdutos(Produto[] listaProdutos) {
        for (int i = 0; i < listaProdutos.length; i++) {
            System.out.printf("Nome do produto: %s | Preço do produto: R$ %.2f%n", listaProdutos[i].getNome(), listaProdutos[i].getPreco());
        }
    }
    public double getPreco() {
        return preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) { this.nome = nome; }

    public void setPreco(double preco) { this.preco = preco; }
}
