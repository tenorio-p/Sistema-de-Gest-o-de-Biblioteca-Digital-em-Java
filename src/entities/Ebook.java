package entities;

public class Ebook extends Publicacao{
    public Ebook(String titulo, String autor, String anoPublicacao, double precoBase, double nota) {
        super(titulo, autor, anoPublicacao, precoBase, nota);
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() * 0.8; // 0.8, pois está sendo aplicado um desconto de 20%
    }

}
