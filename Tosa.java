public class Tosa extends Servicos {

    public Tosa(){
        super("Tosa", "Faz a tosa do seu pet.", 80);
    }
    
    @Override
    public void executar() {
        System.out.println("O pet foi tosado!");
    }

}
