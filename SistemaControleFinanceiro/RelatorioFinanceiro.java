import java.util.List;

public class RelatorioFinanceiro {
    
    // Gera relatório completo
    public void gerar(Conta conta) {
        System.out.println("\n--- Relatório Completo ---");
        exibirResumo(conta.getHistorico(), conta);
    }

    // Gera relatório filtrado por tipo
    public void gerar(Conta conta, String tipo) {
        System.out.println("\n--- Relatório Filtrado por Tipo: " + tipo + " ---");
        List<Transacao> filtradas = conta.getHistorico().stream()
                .filter(t -> t.getTipo().equalsIgnoreCase(tipo))
                .toList();
        
        exibirResumo(filtradas, null);
    }

    // Gera relatório filtrado por valor mínimo
    public void gerar(Conta conta, double valorMinimo) {
        System.out.println("\n--- Relatório Filtrado por Valor Mínimo: R$ " + valorMinimo + " ---");
        List<Transacao> filtradas = conta.getHistorico().stream()
                .filter(t -> t.valor >= valorMinimo)
                .toList();
        
        exibirResumo(filtradas, null);
    }

    // Método auxiliar para não repetir o código de exibição do resumo
    private void exibirResumo(List<Transacao> transacoes, Conta conta) {
        if (transacoes.isEmpty()) {
            System.out.println("Nenhuma transação encontrada.");
            return;
        }

        double totalEntradas = 0;
        double totalSaidas = 0;

        for (Transacao t : transacoes) {
            System.out.println(t.toString());
            if (t.getTipo().equalsIgnoreCase("Receita")) {
                totalEntradas += t.valor;
            } else if (t.getTipo().equalsIgnoreCase("Despesa")) {
                totalSaidas += t.valor;
            }
        }

        System.out.printf("\nTotal de Entradas: R$ %.2f\n", totalEntradas);
        System.out.printf("Total de Saídas: R$ %.2f\n", totalSaidas);
        
        if (conta != null) {
            System.out.printf("Saldo Final: R$ %.2f\n", conta.saldo); // Acessando via Conta, assumindo que foi calculado.
            // Para não quebrar o encapsulamento, o ideal seria conta ter um getSaldo()
        }
        System.out.println("--------------------------");
    }
}
