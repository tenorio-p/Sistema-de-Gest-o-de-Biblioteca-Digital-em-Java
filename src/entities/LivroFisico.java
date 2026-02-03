package entities;

public class LivroFisico extends Publicacao{
    public LivroFisico(String titulo, String autor, String anoPublicacao, double precoBase, double nota) {
        super(titulo, autor, anoPublicacao, precoBase, nota);
    }

    @Override
    public double calcularPrecoFinal() {
        double frete = 15.00;
        return getPrecoBase() + frete;
    }
}
