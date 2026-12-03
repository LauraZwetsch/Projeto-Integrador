package modelo;

public class Administrador{

    private int id_admin;
    private String nome;
    private String senha;

    public Administrador(int id_admin, String nome, String senha){
        this.id_admin = id_admin;
        this.nome = nome;
        this.senha = senha;
    }

    public int getId_admin() {
        return id_admin;
    }
    public void setId_admin(int id_admin) {
        this.id_admin = id_admin;
    } 

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }

}