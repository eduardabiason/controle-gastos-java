package controlegastos.modelo;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;

public abstract class Transacao {

    private static long proximoId = 1;

    // Atributos imutáveis: protected para as subclasses usarem, final para
    // que ninguém altere a transação depois de criada (a Conta só troca o objeto)
    protected final long id;
    protected final String nome;
    protected final String descricao;
    protected final double valor;
    protected final LocalDate data;
    protected final Categoria categoria;

    public Transacao(String nome, String descricao, double valor,
                     LocalDate data, Categoria categoria) {

        this.id = proximoId++;
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public Transacao(String nome, String descricao, double valor,
                     Categoria categoria) {

        this(nome, descricao, valor, LocalDate.now(), categoria);
    }

    // Usado para copiar uma transação mantendo o ID (não consome o gerador)
    protected Transacao(long id, String nome, String descricao, double valor,
                        LocalDate data, Categoria categoria) {

        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public abstract double getEfeito();

    public abstract TipoTransacao getTipo();

    // Cria uma cópia do mesmo tipo com o ID informado
    public abstract Transacao copiarComId(long id);

    public static String formatarValor(double valor) {
        NumberFormat formato = NumberFormat.getNumberInstance(
                Locale.forLanguageTag("pt-BR"));

        formato.setMinimumFractionDigits(2);
        formato.setMaximumFractionDigits(2);

        return formato.format(valor);
    }

    @Override
    public String toString() {
        String efeito = getEfeito() >= 0 ? "+" : "";

        return String.format(
                "ID: %d | Tipo: %s | Nome: %s | Categoria: %s | Valor: %s%s | Data: %s | Descrição: %s",
                id,
                getTipo(),
                nome,
                categoria,
                efeito,
                formatarValor(getEfeito()),
                data,
                descricao
        );
    }

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }

    public Categoria getCategoria() {
        return categoria;
    }
}
