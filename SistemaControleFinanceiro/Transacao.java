import java.time.LocalDate;

public abstract class Transacao {
    protected int id;
    protected String descricao;
    protected double valor;
    protected LocalDate data;

    public Transacao(int id, String descricao, double valor, LocalDate data) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
    }

    public abstract String getTipo();

    public abstract void aplicar(Conta conta);

    @Override
    public String toString() {
        return String.format("ID: %d | Data: %s | Descrição: %s | Valor: R$ %.2f | Tipo: %s", 
                id, data, descricao, valor, getTipo());
    }
}