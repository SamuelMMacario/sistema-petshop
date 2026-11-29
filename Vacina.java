public class Vacina extends Servicos {

    public Vacina() {
        super("Vacina", "Vacinação do seu pet.", 150);
    }
    
    @Override
    public void executar() {
        System.out.println("Seu pet agora está vacinado!");
    }
}