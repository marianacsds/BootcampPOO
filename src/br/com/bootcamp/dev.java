package br.com.bootcamp;

import java.util.LinkedHashSet;
import java.util.Set;

public class dev {
    private String nome;
    private Set<conteudo> conteudosInscritos = new LinkedHashSet<>();
    private Set<conteudo> conteudosConcluidos = new LinkedHashSet<>();

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public Set<conteudo> getConteudosInscritos() {
        return conteudosInscritos;
    }

    public Set<conteudo> getConteudosConcluidos() {
        return conteudosConcluidos;
    }

    public void inscreverBootcamp(bootcamp b) {
        this.conteudosInscritos.addAll(b.getConteudos());
    }

    public void progredir() {
        if(!conteudosInscritos.isEmpty()) {
            conteudo c = conteudosInscritos.iterator().next();
            conteudosConcluidos.add(c);
            conteudosInscritos.remove(c);
        }
    }

    public double calcularTotalXP() {
        return conteudosConcluidos.stream().mapToDouble(conteudo::calcularXP).sum();
    }
}
