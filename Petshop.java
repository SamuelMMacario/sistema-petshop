import java.util.ArrayList;
import java.util.Scanner;

public class Petshop {

    private static final ArrayList<Cliente> clientes = new ArrayList<>();
    private static final ArrayList<OrdemServico> ordens = new ArrayList<>();

    private static int proximaOS = 1;
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n Sistema Petshop");
            System.out.println("1  - Cadastrar cliente");
            System.out.println("2  - Listar clientes");
            System.out.println("3  - Editar cliente");
            System.out.println("4  - Apagar cliente");
            System.out.println("5  - Cadastrar pet");
            System.out.println("6  - Listar pets de um cliente");
            System.out.println("7  - Abrir ordem de serviço");
            System.out.println("8  - Adicionar serviço a uma OS");
            System.out.println("9  - Remover serviço de uma OS");
            System.out.println("10 - Concluir OS (executa os serviços)");
            System.out.println("11 - Cancelar OS");
            System.out.println("12 - Listar ordens de serviço");
            System.out.println("13 - Ver tabela de serviços");
            System.out.println("0  - Sair");
            opcao = lerInt("Escolha: ");

            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> listarClientes();
                case 3 -> editarCliente();
                case 4 -> apagarCliente();
                case 5 -> cadastrarPet();
                case 6 -> listarPets();
                case 7 -> abrirOS();
                case 8 -> adicionarServicoOS();
                case 9 -> removerServicoOS();
                case 10 -> concluirOS();
                case 11 -> cancelarOS();
                case 12 -> listarOS();
                case 13 -> listarServicos();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // Tratamento de input
    private static String lerTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    private static int lerInt(String msg) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(msg));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    // buscas
    private static Cliente buscarCliente(String cpf) {
        for (Cliente c : clientes) {
            if (c.getCPF().equals(cpf))
                return c;
        }
        return null;
    }

    private static OrdemServico buscarOS(int numero) {
        for (OrdemServico os : ordens) {
            if (os.getNumeroOS() == numero)
                return os;
        }
        return null;
    }

    // Cadastrar clientes
    private static void cadastrarCliente() {
        String cpf = lerTexto("CPF: ");
        if (buscarCliente(cpf) != null) {
            System.out.println("Já existe um cliente com esse CPF.");
            return;
        }
        String nome = lerTexto("Nome: ");
        String tel = lerTexto("Telefone: ");
        String email = lerTexto("E-mail: ");
        clientes.add(new Cliente(nome, cpf, tel, email));
        System.out.println("Cliente cadastrado!");
    }

    private static void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (Cliente c : clientes)
            System.out.println(c);
    }

    private static void editarCliente() {
        Cliente c = buscarCliente(lerTexto("CPF do cliente: "));
        if (c == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        System.out.println("(deixe em branco para manter o valor atual)");
        String v = lerTexto("Nome [" + c.getNome() + "]: ");
        if (!v.isEmpty())
            c.setNome(v);
        v = lerTexto("Telefone [" + c.getTelefone() + "]: ");
        if (!v.isEmpty())
            c.setTelefone(v);
        v = lerTexto("E-mail [" + c.getEmail() + "]: ");
        if (!v.isEmpty())
            c.setEmail(v);
        System.out.println("Cadastro atualizado!");
    }

    private static void apagarCliente() {
        Cliente c = buscarCliente(lerTexto("CPF do cliente: "));
        if (c == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        for (OrdemServico os : ordens) {
            if (os.getPet().getDono() == c && os.getStatus().equals(OrdemServico.ABERTA)) {
                System.out.println("Não é possível apagar: há OS aberta para um pet deste cliente.");
                return;
            }
        }
        clientes.remove(c);
        System.out.println("Cliente removido.");
    }

    // pets
    private static void cadastrarPet() {
        Cliente dono = buscarCliente(lerTexto("CPF do dono: "));
        if (dono == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        String nome = lerTexto("Nome do pet: ");
        String especie = lerTexto("Espécie: ");
        String raca = lerTexto("Raça: ");
        int idade = lerInt("Idade: ");
        String porte = lerTexto("Porte (Pequeno/Médio/Grande): ");
        dono.adicionarPet(new Pet(nome, especie, raca, idade, porte, dono));
        System.out.println("Pet cadastrado!");
    }

    private static void listarPets() {
        Cliente c = buscarCliente(lerTexto("CPF do dono: "));
        if (c == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        if (c.getPets().isEmpty()) {
            System.out.println("Este cliente não tem pets cadastrados.");
            return;
        }
        for (int i = 0; i < c.getPets().size(); i++) {
            System.out.println((i + 1) + ". " + c.getPets().get(i));
        }
    }

    // serviços
    private static ArrayList<Servicos> catalogo() {
        ArrayList<Servicos> lista = new ArrayList<>();
        lista.add(new Banho());
        lista.add(new Tosa());
        lista.add(new Vacina());
        return lista;
    }

    private static void listarServicos() {
        ArrayList<Servicos> lista = catalogo();
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ". " + lista.get(i));
        }
    }

    // ordens de serviço
    private static void abrirOS() {
        Cliente c = buscarCliente(lerTexto("CPF do dono: "));
        if (c == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        if (c.getPets().isEmpty()) {
            System.out.println("Cadastre um pet para este cliente primeiro.");
            return;
        }
        for (int i = 0; i < c.getPets().size(); i++) {
            System.out.println((i + 1) + ". " + c.getPets().get(i).getNome());
        }
        int idx = lerInt("Escolha o pet: ") - 1;
        if (idx < 0 || idx >= c.getPets().size()) {
            System.out.println("Pet inválido.");
            return;
        }
        OrdemServico os = new OrdemServico(proximaOS++, c.getPets().get(idx));
        ordens.add(os);
        System.out.println("OS nº " + os.getNumeroOS() + " aberta. Use a opção 8 para adicionar serviços.");
    }

    private static void adicionarServicoOS() {
        OrdemServico os = buscarOS(lerInt("Nº da OS: "));
        if (os == null) {
            System.out.println("OS não encontrada.");
            return;
        }
        listarServicos();
        ArrayList<Servicos> lista = catalogo();
        int idx = lerInt("Escolha o serviço: ") - 1;
        if (idx < 0 || idx >= lista.size()) {
            System.out.println("Serviço inválido.");
            return;
        }
        if (os.adicionarServico(lista.get(idx))) {
            System.out.println("Serviço adicionado! Total: R$ " + String.format("%.2f", os.getValorTotal()));
        } else {
            System.out.println("Esta OS não está aberta.");
        }
    }

    private static void removerServicoOS() {
        OrdemServico os = buscarOS(lerInt("Nº da OS: "));
        if (os == null) {
            System.out.println("OS não encontrada.");
            return;
        }
        System.out.println(os);
        int idx = lerInt("Nº do serviço a remover: ") - 1;
        System.out.println(os.removerServico(idx) ? "Serviço removido." : "Não foi possível remover.");
    }

    private static void concluirOS() {
        OrdemServico os = buscarOS(lerInt("Nº da OS: "));
        if (os == null) {
            System.out.println("OS não encontrada.");
            return;
        }
        if (os.concluir()) {
            System.out.println("OS concluída! Total a pagar: R$ " + String.format("%.2f", os.getValorTotal()));
        } else {
            System.out.println("Não foi possível concluir (OS não está aberta ou não tem serviços).");
        }
    }

    private static void cancelarOS() {
        OrdemServico os = buscarOS(lerInt("Nº da OS: "));
        if (os == null) {
            System.out.println("OS não encontrada.");
            return;
        }
        System.out.println(os.cancelar() ? "OS cancelada." : "Só é possível cancelar OS abertas.");
    }

    private static void listarOS() {
        if (ordens.isEmpty()) {
            System.out.println("Nenhuma OS registrada.");
            return;
        }
        for (OrdemServico os : ordens) {
            System.out.println(os);
            System.out.println("--------------------");
        }
    }
}