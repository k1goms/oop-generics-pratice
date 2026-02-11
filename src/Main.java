public class Main {
    public static void main(String[] args) {

        BolsaNinja<Equipamento> bolsa = new BolsaNinja<>();

        bolsa.addEquipamento(new Shuriken("Flamejante", 10.0, Tamanho.MEDIO));
        bolsa.addEquipamento(new Pergaminho("Sagrado", 100.0, "Jutsus Milenares"));

        bolsa.listarEquipamentos();

        /*
        A bolsa de quipamentos só aceita subclasses que herdam de Equipamento, funcionando a ideia de restriçao de tipos mesmo usando genericos
        bolsa.addEquipamento(new ClasseQualquer("Teste"));
        isso retorna:
            Required type: Equipamento
            Provided: ClasseQualquer
        */


    }
}
