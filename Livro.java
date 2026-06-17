public class Livro extends ItemBiblioteca implements Emprestavel {

    private Autor autor;
    private CategoriaLivro categoria;
    private boolean emprestado;

    public Livro(String titulo, Autor autor, CategoriaLivro categoria) {
        super(titulo);
        this.autor = autor;
        this.categoria = categoria;
    }

    @Override
    public void emprestar() {
        emprestado = true;
    }

    @Override
    public void devolver() {
        emprestado = false;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println(
            titulo + " - " +
            autor.getNome() + " - " +
            categoria
        );
    }

    @Override
    public String toString() {
        return titulo + ";" +
               autor.getNome() + ";" +
               categoria;
    }
}