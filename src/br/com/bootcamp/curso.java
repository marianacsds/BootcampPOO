package br.com.bootcamp;

public class curso extends conteudo {
    private int cargaHoraria;

    public curso(String titulo, String descricao, int cargaHoraria) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public double calcularXP() {
        return cargaHoraria * 10d;
    }
}
