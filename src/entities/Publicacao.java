package entities;

import services.Avaliavel;

public abstract class Publicacao implements Avaliavel {
    private String titulo;
    private String autor;
    private String anoPublicacao;
    private double precoBase;
    private double nota;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(String anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    public Publicacao(String titulo, String autor, String anoPublicacao, double precoBase, double nota) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        if (precoBase < 0) {
            throw new IllegalArgumentException("Preço Inválido!");
        } else{
            this.precoBase = precoBase;
        }
        this.nota = nota;
    }
    @Override
    public double getNota() {
        return this.nota;
    }

    public abstract double calcularPrecoFinal();
}
