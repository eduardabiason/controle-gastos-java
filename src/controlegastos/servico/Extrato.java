
package controlegastos.servico;

import controlegastos.modelo.Categoria;
import controlegastos.modelo.Transacao;

import java.time.LocalDate;

public class Extrato {
    private final Conta conta;

    public Extrato(Conta conta) { this.conta = conta; }

    // POLIMORFISMO POR SOBRECARGA: métodos com o mesmo nome
    // e diferentes parâmetros.
    // Extrato completo com saldo acumulado e saldo final
    public void imprimir() {
        System.out.println("=== Extrato completo de " +
                conta.getTitular().getNome() + " ===");

        double saldoAcumulado = 0.0;

        for (Transacao t : conta.getTransacoes()) {
            saldoAcumulado += t.getEfeito();

            System.out.println(t);
            System.out.println("Saldo acumulado: R$ " +
                    Formatador.formatar(saldoAcumulado));
        }

        System.out.println("Saldo final: R$ " +
                Formatador.formatar(conta.getSaldo()));
    }

    // Extrato filtrado por categoria
    public void imprimir(Categoria categoria) {
        System.out.println("=== Extrato da categoria " +
                categoria + " ===");

        boolean encontrou = false;

        for (Transacao t : conta.getTransacoes()) {
            if (t.getCategoria() == categoria) {
                System.out.println(t);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma transação encontrada nesta categoria.");
        }
    }

    // Extrato filtrado por intervalo de datas
    public void imprimir(LocalDate inicio, LocalDate fim) {
        if (inicio == null || fim == null || inicio.isAfter(fim)) {
            System.out.println("Intervalo de datas inválido.");
            return;
        }

        System.out.println("=== Extrato de " + inicio + " a " + fim + " ===");

        boolean encontrou = false;

        for (Transacao t : conta.getTransacoes()) {
            LocalDate data = t.getData();

            if (data != null && !data.isBefore(inicio) &&
                    !data.isAfter(fim)) {
                System.out.println(t);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma transação encontrada neste período.");
        }
    }
}
