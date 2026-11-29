import java.util.ArrayList;

public class Cliente {

    private String nome;
    private String CPF;
    private String telefone;
    private String email;
    // Para clientes com mais de um pet
    private ArrayList<Pet> pets;

    public Cliente(String nome, String CPF, String telefone, String email) {
        this.nome = nome;
        this.CPF = CPF;
        this.telefone = telefone;
        this.email = email;
        this.pets = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getCPF() {
        return CPF;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public ArrayList<Pet> getPets() {
        return pets;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void adicionarPet(Pet pet) {
        pets.add(pet);
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | CPF: " + CPF + " | Telefone: " + telefone
                + " | e-mail: " + email + " | Pets: " + pets.size();
    }
}