class Livro extends ItemAcervo implements Reservavel {
    int paginas;

    public Livro(String titulo, String autor, int paginas) {
        super(titulo, autor);
        this.paginas = paginas;
    }

    @Override
    public void exibirFichaCatalografica() {
        super.exibirFichaCatalografica();
        System.out.println("Páginas: " + paginas);
    }

    @Override
    public void reservar() {
        System.out.println("Livro reservado: " + titulo);
    }
}