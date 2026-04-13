package exercicioDuelo.application;

import exercicioDuelo.entities.Personagem;

public class Main {
    public static void main(String[] args) {
        Personagem cavaleiro = new Personagem();
        cavaleiro.nome = "Arthur";
        cavaleiro.vida = 100;
        cavaleiro.ataque = 40;

        Personagem dragao = new Personagem();
        dragao.nome = "Berdokk";
        dragao.vida = 200;
        dragao.ataque = 160;

        cavaleiro.receberDano(dragao.ataque);
        System.out.printf("%s recebeu um ataque de %s e tomou %d de dano!%n", cavaleiro.nome, dragao.nome, dragao.ataque);
        dragao.receberDano(cavaleiro.ataque);
        System.out.printf("%s recebeu um ataque de %s e tomou %d de dano!%n", dragao.nome, cavaleiro.nome, cavaleiro.ataque);

        cavaleiro.mostrarStatus();
        dragao.mostrarStatus();
        System.out.println("Fim do duelo");
    }
}
