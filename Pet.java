public class Pet {
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private String porte;
    private Cliente dono;

    public Pet(String nome, String especie, String raca, int idade, String porte, Cliente dono) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.porte = porte;
        this.dono = dono;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaca() {
        return raca;
    }

    public int getIdade() {
        return idade;
    }

    public String getPorte() {
        return porte;
    }

    public Cliente getDono() {
        return dono;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Espécie: " + especie + " | Raça: " + raca
                + " | Idade: " + idade + " | Porte: " + porte
                + " | Dono: " + dono.getNome();
    }
}