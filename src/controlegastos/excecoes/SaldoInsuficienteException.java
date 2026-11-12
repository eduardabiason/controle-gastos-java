package controlegastos.excecoes;

public class SaldoInsuficienteException extends ControleGastosException {

	private static final long serialVersionUID = 1L;
	
	public SaldoInsuficienteException(double saldoAtual, double valorTentado) {
        super(String.format(
        		"Operação cancelada. Saldo atual R$%.2f | Valor da transferência: R$%2.f", saldoAtual, valorTentado));
    }
}
