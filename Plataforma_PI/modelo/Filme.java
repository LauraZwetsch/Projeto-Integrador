package modelo;

public class Filme extends Conteudo{
    
    private int id_filme;
    private int duracao_min;

    public Filme(String titulo, int ano_lancamento, int classificacao, int id_filme, int duracao_min) {
        super(titulo, ano_lancamento, classificacao);
        this.id_filme = id_filme;
        this.duracao_min = duracao_min;
    }

    public int getId_filme() {
        return id_filme;
    }
    public void setId_filme(int id_filme) {
        this.id_filme = id_filme;
    }

    public int getDuracao_min() {
        return duracao_min;
    }
    public void setDuracao_min(int duracao_min) {
        this.duracao_min = duracao_min;
    }

}