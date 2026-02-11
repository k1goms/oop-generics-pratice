public enum Tamanho {

    PEQUENO("Pequeno"),
    MEDIO("Medio"),
    GRANDE("Grande");

    private final String descricao;

    Tamanho(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

}
