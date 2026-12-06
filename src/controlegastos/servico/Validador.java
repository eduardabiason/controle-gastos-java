package controlegastos.servico;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.ControleGastosException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.modelo.Transacao;

public class Validador {
    private Validador() { } // classe utilitária, não instanciável

    // Ordem do enunciado: nome/descrição -> categoria -> valor
    public static void validar(Transacao t) throws ControleGastosException {
        validarNomeDescricao(t);
        validarCategoria(t);
        validarValor(t);
    }

    private static void validarNomeDescricao(Transacao t) throws NomeInvalidoOuNuloException {
        if (textoVazio(t.getNome())) {
            throw new NomeInvalidoOuNuloException(
                    "O nome da transação não pode ser nulo ou vazio.");
        }
        if (textoVazio(t.getDescricao())) {
            throw new NomeInvalidoOuNuloException(
                    "A descrição da transação não pode ser nula ou vazia.");
        }
    }

    // Verifica se a categoria existe e corresponde ao tipo da transação
    private static void validarCategoria(Transacao t) throws CategoriaNaoDefinidaException {
        if (t.getCategoria() == null) {
            throw new CategoriaNaoDefinidaException(
                    "A transação precisa possuir uma categoria.");
        }

        if (t.getCategoria().getTipo() != t.getTipo()) {
            throw new CategoriaNaoDefinidaException(
                    "A categoria " + t.getCategoria()
                    + " não é compatível com uma transação do tipo " + t.getTipo() + ".");
        }
    }

    private static void validarValor(Transacao t) throws ValorInvalidoException {
        if (t.getValor() <= 0) {
            throw new ValorInvalidoException(
                    "O valor da transação deve ser maior que zero.");
        }
    }

    static boolean textoVazio(String s) {
        return s == null || s.trim().isEmpty();
    }
}
