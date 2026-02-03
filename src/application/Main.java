package application;

import entities.Ebook;
import entities.LivroFisico;
import entities.Publicacao;
import services.Avaliavel;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Publicacao> acervo = new ArrayList<>();

        acervo.add(new LivroFisico("O Hobbit", "Tolkien", "1937", 50.0, 9.6));
        acervo.add(new Ebook("Java Moderno", "Tenório", "2024", 80.0, 10));
        acervo.add(new Ebook("Clean Code", "Robert Martin", "2008", 40.0, 9.6));
        acervo.add(new LivroFisico("Dom Casmurro", "Machado de Assis", "1899", 30.0, 9.8));

        // filtra e retorna apenas os Ebooks que custam menos de R$ 50,00
        System.out.println("--- Ebooks Baratos ---");
        acervo.stream()
                .filter(p -> p instanceof Ebook) // Filtra apenas se for Ebook
                .filter(p -> p.calcularPrecoFinal() < 50.0) // Filtra pelo preço
                .forEach(p -> System.out.println(p.getTitulo()));

        // Ordenar por Ano de Publicação (do mais antigo para o novo)
        // Sem usar Comparable, usando um Comparator via Lambda
        System.out.println("\n--- Ordenado por Ano ---");
        acervo.sort((p1, p2) -> p1.getAnoPublicacao().compareTo(p2.getAnoPublicacao()));
        acervo.forEach(p -> System.out.println(p.getAnoPublicacao() + " - " + p.getTitulo()));

        // Cria um Mapa que agrupa os livros por Autor automaticamente!
        Map<String, List<Publicacao>> livrosPorAutor = acervo.stream()
                .collect(Collectors.groupingBy(Publicacao::getAutor));

        System.out.println("\n--- Livros por Autor ---");
        livrosPorAutor.forEach((autor, lista) -> {
            System.out.println("Autor: " + autor + " | Livros: " +
                    lista.stream().map(Publicacao::getTitulo).toList());
        });
        System.out.println();

        // Busca o livro de maior nota
        Publicacao melhorLivro = acervo.stream()
                .max(Comparator.comparingDouble(Avaliavel::getNota))
                .orElse(null);
        System.out.println("Livro de maior nota: " + melhorLivro.getTitulo());

        // Calcula a média de notas da lista
        double mediaNotas = acervo.stream()
                .mapToDouble(Avaliavel::getNota)
                .average()  // Calcula a média
                .orElse(0.0);  // Se a lista estiver vazia, retorna 0.0

        System.out.println("Média de avaliação do acervo: " + mediaNotas);
    }
}