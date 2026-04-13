package exercicioDuelo.entities;

public class Personagem {
    public String nome;
    public int vida;
    public int ataque;

    public void receberDano(int danoGolpe) {
        this.vida -= danoGolpe;
    }

    public void mostrarStatus() {
        if (this.vida <= 0) {
            this.vida = 0;
            System.out.printf("%s chegou a 0 de vida e foi derrotado!%n", this.nome);
        }

    }
}
