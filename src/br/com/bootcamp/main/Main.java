package br.com.bootcamp.main;

import br.com.bootcamp.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        curso curso1 = new curso("Java Básico", "Aprender Java do zero", 8);
        curso curso2 = new curso("Java OO", "Aprender Orientação a Objetos em Java", 10);

        mentoria mentoria1 = new mentoria("Mentoria Java", "Tire suas dúvidas sobre Java", LocalDate.now());

        bootcamp bootcamp1 = new bootcamp();
        bootcamp1.setNome("Bootcamp Java Developer");
        bootcamp1.setDescricao("aprenda Java do básico ao avançado");
        bootcamp1.getConteudos().add(curso1);
        bootcamp1.getConteudos().add(curso2);
        bootcamp1.getConteudos().add(mentoria1);

        dev dev1 = new dev();
        dev1.setNome("Mariana");
        dev1.inscreverBootcamp(bootcamp1);
        dev1.progredir();

        System.out.println("Conteúdos inscritos de " + dev1.getNome() + ": " + dev1.getConteudosInscritos());
        System.out.println("Conteúdos concluídos de " + dev1.getNome() + ": " + dev1.getConteudosConcluidos());
        System.out.println("XP total: " + dev1.calcularTotalXP());
    }
}
