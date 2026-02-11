/*
 * Classe abstrata que representa um conceito genérico de Equipamento.
 *
 * ABSTRAÇÃO:
 * - Não pode ser instanciada diretamente.
 * - Define um modelo base para todos os equipamentos.
 * - Obriga as subclasses a implementarem o comportamento "usar()".
 *
 * HERANÇA:
 * - Outras classes (ex: Pergaminho, Shuriken, Pergaminho)
 *   devem estender Equipamento.
 * - Compartilham atributos e comportamento comum.
 *
 * ENCAPSULAMENTO:
 * - Os atributos são privados.
 * - O acesso é controlado por getters e setters.
 */
public abstract class Equipamento {

    // Atributos comuns a todo equipamento
    private String nome;
    private double dano;

    /*
     * Construtor da classe abstrata.
     * Mesmo sendo abstrata, ela pode (e deve)
     * inicializar atributos comuns às subclasses.
     */
    public Equipamento(String nome, double dano) {
        this.nome = nome;
        this.dano = dano;
    }

    /*
     * Método abstrato.
     * Representa um comportamento obrigatório.
     * Cada subclasse deve definir como o equipamento será usado.
     */
    public abstract void usar();

    // Getter para acessar o nome (encapsulamento)
    public String getNome() {
        return nome;
    }

    // Setter permite alterar o nome (se fizer sentido na regra de negócio)
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter para acessar o dano
    public double getDano() {
        return dano;
    }

    // Setter para modificar o dano
    public void setDano(double dano) {
        this.dano = dano;
    }
}
