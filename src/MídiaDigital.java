class MidiaDigital extends ItemAcervo {
    String formato;

    public MidiaDigital(String titulo, String autor, String formato) {
        super(titulo, autor);
        this.formato = formato;
    }

    @Override
    public void exibirFichaCatalografica() {
        super.exibirFichaCatalografica();
        System.out.println("Formato: " + formato);
    }
}
