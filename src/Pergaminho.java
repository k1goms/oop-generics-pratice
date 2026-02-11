public final class Pergaminho extends Equipamento {

    private String conteudo;

    public Pergaminho(String nome, double dano, String conteudo) {
        super(nome, dano);
        this.conteudo = conteudo;
    }

    @Override
    public void usar() {
        System.out.printf("Usando um pergaminho %s, seu conteudo é (Dano máximo: %.2f)\n",
                this.getNome(),
                this.getConteudo(),
                this.getDano());
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    @Override
    public String toString() {
        return "Pergaminho " + getNome() + "| Dano: " +  getDano() + "| Conteúdo: " + getConteudo();
    }
}
