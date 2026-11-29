public class Banho extends Servicos {

    public Banho() {
        super("Banho", "Banho completo no pet.", 50);
    }

    @Override
    public void executar() {
        System.out.println("Banho realizado no pet!");
    }
}