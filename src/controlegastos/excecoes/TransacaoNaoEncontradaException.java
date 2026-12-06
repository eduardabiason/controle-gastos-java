package controlegastos.excecoes;

public class TransacaoNaoEncontradaException extends ControleGastosException {
    public TransacaoNaoEncontradaException(long id) {
        super("Transação não encontrada: " + id);
    }
}