package controlegastos.modelo;

import java.time.LocalDate;

public class Despesa extends Transacao {
    public Despesa(String nome, String descricao, double valor,
                   LocalDate data, Categoria categoria) {
        super(nome, descricao, valor, data, categoria);
    }

    @Override
    public TipoTransacao getTipo() { return TipoTransacao.DESPESA; }

    @Override 
    public double getEfeito() { return -valor; }
}
