import java.util.ArrayList;
import java.util.List;

/*
 * Classe genérica com tipo limitado:
 * T deve ser Equipamento ou uma subclasse.
 * Garante type safety ao restringir os itens armazenados.
 */
public final class BolsaNinja<T extends Equipamento> {

    private final List<T> equipamentos = new ArrayList<>();

    public BolsaNinja() {};

    public void addEquipamento(T equipamento) {
        if (equipamento == null) {
            throw new IllegalArgumentException("Equipamento não pode ser vazio");
        }

        equipamentos.add(equipamento);
        System.out.printf("Equipamento %s %s adicionado com sucesso!\n", equipamento.getClass().getSimpleName(),equipamento.getNome());

    }

    public void listarEquipamentos() {
        System.out.println("Equipamentos:");
        equipamentos.forEach(System.out::println);
    }

//    public List<T> getEquipamentos() {
//        return List.copyOf(equipamentos); // lista imutável
//    }



}
