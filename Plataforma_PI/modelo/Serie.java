package modelo;

public class Serie extends Conteudo{
    
    private int id_serie;
    private int temporadas;
    private int episodios;
    
    public Serie(String titulo, int ano_lancamento, int classificacao, int id_serie, int temporadas, int episodios) {
        super(titulo, ano_lancamento, classificacao);
        this.id_serie = id_serie;
        this.temporadas = temporadas;
        this.episodios = episodios;
    }

    public int getId_serie() {
        return id_serie;
    }
    public void setId_serie(int id_serie) {
        this.id_serie = id_serie;
    }

    public int getTemporadas() {
        return temporadas;
    }
    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getEpisodios() {
        return episodios;
    }
    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

}