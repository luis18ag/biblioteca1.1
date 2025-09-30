class Membro {
    String nome;
    int id;

    public Membro(String nome, int id) {
        this.nome = nome;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Membro: " + nome + " (ID: " + id + ")";
    }
}