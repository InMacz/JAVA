import java.time.LocalDate;

public class Despesa extends Transacao {
    private String categoria;

    public Despesa(int id, String descricao, double valor, LocalDate data, String categoria) {
        super(id, descricao, valor, data);
        this.categoria = categoria;
    }

    @Override
    public void aplicar(Conta conta) {
        conta.sacar(this.valor);
    }

    @Override
    public String getTipo() {
        return "Despesa";
    }

    @Override
    public String toString() {
        return super.toString() + " | Categoria: " + categoria;
    }
}