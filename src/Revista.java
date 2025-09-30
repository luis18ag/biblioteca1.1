class Revista extends ItemAcervo implements Reservavel {
    int edicao;

    public Revista(String titulo, String autor, int edicao) {
        super(titulo, autor);
        this.edicao = edicao;
    }

    @Override
    public void exibirFichaCatalografica() {
        super.exibirFichaCatalografica();
        System.out.println("Edição: " + edicao);
    }

    @Override
    public void reservar() {
        System.out.println("Revista reservada: " + titulo);
    }
}
