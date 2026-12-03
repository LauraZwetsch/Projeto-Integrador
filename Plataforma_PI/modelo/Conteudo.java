package modelo;

public abstract class Conteudo {
    
    private  String titulo;
    private  int ano_lancamento;
    private  int classificacao;

    public Conteudo(String titulo, int ano_lancamento, int classificacao) {
        this.titulo = titulo;
        this.ano_lancamento = ano_lancamento;
        this.classificacao = classificacao;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAno_lancamento() {
        return ano_lancamento;
    }
    public void setAno_lancamento(int ano_lancamento) {
        this.ano_lancamento = ano_lancamento;
    }

    public int getClassificacao() {
        return classificacao;
    }
    public void setClassificacao(int classificacao) {
        this.classificacao = classificacao;
    }

}