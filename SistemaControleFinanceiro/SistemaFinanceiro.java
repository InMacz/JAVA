import java.time.LocalDate;
import java.util.Scanner;

public class SistemaFinanceiro {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Conta conta = new Conta("Felipe", 0.0);
        RelatorioFinanceiro relatorio = new RelatorioFinanceiro();
        int idCounter = 1;

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== CONTROLE FINANCEIRO PESSOAL =====");
            System.out.println("1. Adicionar Receita");
            System.out.println("2. Adicionar Despesa");
            System.out.println("3. Exibir Extrato Completo");
            System.out.println("4. Exibir Saldo");
            System.out.println("5. Gerar Relatório (por tipo)");
            System.out.println("6. Gerar Relatório (por valor mínimo)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha após o int

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("Descrição da Receita: ");
                        String descReceita = scanner.nextLine();
                        System.out.print("Valor: R$ ");
                        double valorReceita = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Origem (Ex: Salário, Freelance): ");
                        String origem = scanner.nextLine();

                        Receita receita = new Receita(idCounter++, descReceita, valorReceita, LocalDate.now(), origem);
                        conta.adicionarTransacao(receita);
                        System.out.println("Receita adicionada com sucesso!");
                        break;

                    case 2:
                        System.out.print("Descrição da Despesa: ");
                        String descDespesa = scanner.nextLine();
                        System.out.print("Valor: R$ ");
                        double valorDespesa = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Categoria (Ex: Alimentação, Transporte): ");
                        String categoria = scanner.nextLine();

                        Despesa despesa = new Despesa(idCounter++, descDespesa, valorDespesa, LocalDate.now(), categoria);
                        conta.adicionarTransacao(despesa);
                        System.out.println("Despesa adicionada com sucesso!");
                        break;

                    case 3:
                        conta.exibirExtrato();
                        break;

                    case 4:
                        conta.exibirSaldo();
                        break;

                    case 5:
                        System.out.print("Qual tipo deseja filtrar (Receita / Despesa)? ");
                        String tipo = scanner.nextLine();
                        relatorio.gerar(conta, tipo);
                        break;

                    case 6:
                        System.out.print("Qual o valor mínimo para filtrar? R$ ");
                        double valorMin = scanner.nextDouble();
                        relatorio.gerar(conta, valorMin);
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("ERRO: " + e.getMessage());
                // Por exemplo, se tentar sacar/adicionar despesa e não tiver saldo
            }
        }
        scanner.close();
    }
}
