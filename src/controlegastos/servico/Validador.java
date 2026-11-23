package controlegastos.servico;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.ControleGastosException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.modelo.Transacao;

public class Validador {
    private Validador() { } // classe utilitária, não instanciável

    public static void validar(Transacao t) throws ControleGastosException {
        validarNomeDescricao(t);
        validarCategoria(t);
        validarValor(t);
    }

    private static void validarNomeDescricao(Transacao t) throws NomeInvalidoOuNuloException {

    }

    private static void validarCategoria(Transacao t) throws CategoriaNaoDefinidaException {
      
    }

    private static void validarValor(Transacao t) throws ValorInvalidoException {
        
    }

    static boolean textoVazio(String s) {
        return s == null || s.trim().isEmpty();
    }
}
