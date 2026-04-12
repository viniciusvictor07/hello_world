package exercicioCinema.entities;

public class Filme {
    public String nomeFilme;
    public int capacidadeFilme;
    public int ingressosVendidos;

    public void venderIngresso(int qntVendida) {
        if (qntVendida > vagasRestantes()) {
            System.out.println("Venda não realizada! Não há vagas suficientes.");
        } else {
            ingressosVendidos += qntVendida;
        }
    }

    public int vagasRestantes() {
        return capacidadeFilme - ingressosVendidos;
    }

    public void status() {
        System.out.printf("Filme: %s | Capacidade: %d |Vagas Restantes: %d\n", nomeFilme, capacidadeFilme, vagasRestantes());
    }
}