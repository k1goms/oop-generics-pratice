public final class Shuriken extends Equipamento{

    public Tamanho tamanho;

    public Shuriken(String nome, double dano, Tamanho tamanho) {
        super(nome, dano);
        this.tamanho = tamanho;
    }

    @Override
    public void usar() {
        System.out.printf("Usando uma shuriken %s, de tamanho %s! (Dano máximo: %.2f)\n",
                this.getNome(),
                this.getTamanho().getDescricao(),
                this.getDano());
    }

    public Tamanho getTamanho() {
        return tamanho;
    }

    public void setTamanho(Tamanho tamanho) {
        this.tamanho = tamanho;
    }

    @Override
    public String toString() {
        return "Shuriken " + getNome() + "| Dano: " +  getDano() + "| Tamanho: " + getTamanho().getDescricao();
    }
}
