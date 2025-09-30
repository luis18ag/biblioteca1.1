class ItemAcervo {
    String titulo;
    String autor;

    public ItemAcervo(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public void exibirFichaCatalografica() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
    }
}