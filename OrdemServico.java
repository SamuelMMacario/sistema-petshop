import java.util.ArrayList;

public class OrdemServico {

    
    public static final String ABERTA = "Aberta";
    public static final String CONCLUIDA = "Concluída";
    public static final String CANCELADA = "Cancelada";

    private int numeroOS;
    private Pet pet;
    private ArrayList<Servicos> servicos;
    private String status;

    public OrdemServico(int numeroOS, Pet pet) {
        this.numeroOS = numeroOS;
        this.pet = pet;
        this.servicos = new ArrayList<>();
        this.status = ABERTA;
    }

    public int getNumeroOS() {
        return numeroOS;
    }

    public Pet getPet() {
        return pet;
    }

    public ArrayList<Servicos> getServicos() {
        return servicos;
    }

    public String getStatus() {
        return status;
    }

    public void setNumeroOS(int numeroOS) {
        this.numeroOS = numeroOS;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean adicionarServico(Servicos servico) {
        // verifica se a OS ainda pode ser altereda
        if (!status.equals(ABERTA)) {
            return false;
        }
        servicos.add(servico);
        return true;
    }

    public boolean removerServico(int indice) {
        if (!status.equals(ABERTA) || indice < 0 || indice >= servicos.size()) {
            return false;
        }
        servicos.remove(indice);
        return true;
    }

    // Faz o calcula do valor total dos servicos
    public double getValorTotal() {
        double total = 0;
        for (Servicos s : servicos) {
            total += s.calcularPreco();
        }
        return total;
    }

    public boolean concluir() {
        if (!status.equals(ABERTA) || servicos.isEmpty()) {
            return false;
        }
        for (Servicos s : servicos) {
            s.executar();
        }
        status = CONCLUIDA;
        return true;
    }

    public boolean cancelar() {
        if (!status.equals(ABERTA)) {
            return false;
        }
        status = CANCELADA;
        return true;
    }

    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("OS nº ").append(numeroOS)
                .append(" | Pet: ").append(pet.getNome())
                .append(" (dono: ").append(pet.getDono().getNome()).append(")")
                .append(" | Status: ").append(status).append("\n");
        if (servicos.isEmpty()) {
            sb.append("   (nenhum serviço adicionado)\n");
        } else {
            for (int i = 0; i < servicos.size(); i++) {
                sb.append("   ").append(i + 1).append(". ").append(servicos.get(i)).append("\n");
            }
        }
        sb.append("   Valor total: R$ ").append(String.format("%.2f", getValorTotal()));
        return sb.toString();
    }
}