package controlegastos.modelo;

import java.time.LocalDate;

public class Receita extends Transacao {
    public Receita(String nome, String descricao, double valor,
                   LocalDate data, Categoria categoria) {
        super(nome, descricao, valor, data, categoria);
    }

    @Override
    public TipoTransacao getTipo() { return TipoTransacao.RECEITA; }

    @Override 
    public double getEfeito() { return valor; }
}
