package modelo;

public class Perfil_cliente {
    
    private int id_perfil;
    private Cliente cliente;
    private String nome_perfil;
    private String classificacao;

    public Perfil_cliente(int id_perfil, Cliente cliente, String nome_perfil, String classificacao) {
        this.id_perfil = id_perfil;
        this.cliente = cliente;
        if (cliente != null) {
            cliente.adicionarPerfil(this);
        }
        this.nome_perfil = nome_perfil;
        this.classificacao = classificacao;
    }

    public int getId_perfil() {
        return id_perfil;
    }
    public void setId_perfil(int id_perfil) {
        this.id_perfil = id_perfil;
    }

    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getNome_perfil() {
        return nome_perfil;
    }
    public void setNome_perfil(String nome_perfil) {
        this.nome_perfil = nome_perfil;
    }
    
    public String getClassificacao() {
        return classificacao;
    }
    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }
    
}