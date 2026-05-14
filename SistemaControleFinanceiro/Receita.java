import java.time.LocalDate;

public class Receita extends Transacao {
    private String origem;

    public Receita(int id, String descricao, double valor, LocalDate data, String origem) {
        super(id, descricao, valor, data);
        this.origem = origem;
    }

    @Override
    public void aplicar(Conta conta) {
        conta.depositar(this.valor);
    }

    @Override
    public String getTipo() {
        return "Receita";
    }

    @Override
    public String toString() {
        return super.toString() + " | Origem: " + origem;
    }
}