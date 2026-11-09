package controlegastos.modelo;

import java.time.LocalDate;

public abstract class Transacao {
    private static int proximoId = 1; // elemento estático: gerador de IDs

    private final int id;
    protected String nome;
    protected String descricao;
    protected double valor;
    protected LocalDate data;
    protected Categoria categoria;

    protected Transacao(String nome, String descricao, double valor,
                        LocalDate data, Categoria categoria) {
        this.id = proximoId++;
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public double getValor() { return valor; }
    public LocalDate getData() { return data; }
    public Categoria getCategoria() { return categoria; }

    public abstract TipoTransacao getTipo();

    public abstract double getEfeito();
}
