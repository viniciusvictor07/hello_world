package exercicioSmartwatch.entities;

public class Smartwatch {
    public String modelo;
    public double preco;
    public int qntEstoque;

    public double valorTotalEstoque() {
        if (qntEstoque <= 0) {
            return 0;
        }
        return qntEstoque * preco;
    }

    public void adicionarEstoque(int qnt) {
        qntEstoque += qnt;
    }

    public void removerEstoque(int qnt) {
        qntEstoque -= qnt;
    }

    public String toString() {
        return String.format("Modelo: %s, Preço: R$ %.2f, Quantidade no estoque: %d unidades, Total: R$ %.2f", modelo, preco, qntEstoque, valorTotalEstoque());
    }
}
