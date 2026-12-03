package modelo;

public class Plano{

    private int id_plano;
    private String nome;

    public Plano(int id_plano, String nome){
        this.id_plano = id_plano;
        this.nome = nome;
    }

    public int getId_plano() {
        return id_plano;
    }
    public void setId_plano(int id_plano) {
        this.id_plano = id_plano;
    } 

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    } 
}