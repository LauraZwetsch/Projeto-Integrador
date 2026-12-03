package modelo;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private int id_cliente;
    private String nome;
    private String senha;
    private Plano plano;
    private List<Perfil_cliente> perfis;

    public Cliente(int id_cliente, String nome, String senha, Plano plano) {
        this.id_cliente = id_cliente;
        this.nome = nome;
        this.senha = senha;
        this.plano = plano;
        this.perfis = new ArrayList<Perfil_cliente>();
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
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

    public Plano getPlano() {
        return plano;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    public List<Perfil_cliente> getPerfis() {
        return perfis;
    }

    public void adicionarPerfil(Perfil_cliente perfil) {
        if (!perfis.contains(perfil)) {
            perfis.add(perfil);
            perfil.setCliente(this);
        }
    }
}