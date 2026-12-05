package controlegastos.excecoes;

import java.util.Locale;

public class SaldoInsuficienteException extends ControleGastosException {

    private static final long serialVersionUID = 1L;

    public SaldoInsuficienteException(double saldoAtual, double valorTentado) {
        super(String.format(Locale.forLanguageTag("pt-BR"),
                "Operação cancelada. Saldo atual: R$ %,.2f | Valor da operação: R$ %,.2f",
                saldoAtual, Math.abs(valorTentado)));
    }
}