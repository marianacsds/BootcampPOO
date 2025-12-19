package br.com.bootcamp;

import java.util.LinkedHashSet;
import java.util.Set;

public class bootcamp {
    private String nome;
    private String descricao;
    private Set<conteudo> conteudos = new LinkedHashSet<>();

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Set<conteudo> getConteudos() {
        return conteudos;
    }
}
