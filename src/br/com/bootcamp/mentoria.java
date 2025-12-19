package br.com.bootcamp;

import java.time.LocalDate;

public class mentoria extends conteudo {
    private LocalDate data;

    public mentoria(String titulo, String descricao, LocalDate data) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.data = data;
    }

    @Override
    public double calcularXP() {
        return 20d;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return titulo;
    }
}
