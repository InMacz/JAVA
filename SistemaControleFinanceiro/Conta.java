import java.util.ArrayList;
import java.util.List;

public class Conta {
    private String titular;
    private double saldo;
    private List<Transacao> historico;

    public Conta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
        this.historico = new ArrayList<>();
    }

    public void depositar(double valor) {
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (valor > this.saldo) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar o saque.");
        }
        this.saldo -= valor;
    }
    
    public void adicionarTransacao(Transacao t) {
        t.aplicar(this); // Aplica o efeito da transação (deposita ou saca)
        this.historico.add(t);
    }

    public void exibirExtrato() {
        System.out.println("=== Extrato da Conta de " + this.titular + " ===");
        if (historico.isEmpty()) {
            System.out.println("Nenhuma transação registrada.");
        } else {
            for (Transacao t : historico) {
                System.out.println(t.toString());
            }
        }
        exibirSaldo();
        System.out.println("===============================");
    }   

    public void exibirSaldo() {
        System.out.printf("Saldo atual: R$ %.2f\n", this.saldo);
    }

    public List<Transacao> getHistorico() {
        return historico;
    }
}