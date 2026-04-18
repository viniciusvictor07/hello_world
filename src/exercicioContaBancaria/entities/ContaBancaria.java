package exercicioContaBancaria.entities;

public class ContaBancaria {
    private final String nomeUsuario;
    private String senhaUsuario;
    private double saldoUsuario;

    public ContaBancaria(String nomeUsuario, String senhaUsuario) {
        this.nomeUsuario = nomeUsuario;
        this.senhaUsuario = senhaUsuario;
    }

    public void depositarValor(double valor) {
        if (valor > 0) {
            this.saldoUsuario += valor;
        } else {
            System.out.println("Valor de deposito invalido");
        }
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public double getSaldoUsuario() {
        return saldoUsuario;
    }

    public void setSenhaUsuario(String senhaUsuario) {
        this.senhaUsuario = senhaUsuario;
    }
}
