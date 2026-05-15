package br.edu.tecprog.associacao.model;


public class Empresa {
    private String nomeEmpresa;
    private Funcionario[] funcionarios;
    private Cliente[] clientes;
    private int contadorFunc = 0;
    private int contadorCli = 0;

    public Empresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
        // Inicializando os arrays com os tamanhos solicitados
        this.funcionarios = new Funcionario[5];
        this.clientes = new Cliente[10];
    }

    // Adiciona um funcionário se houver espaço no array
    public void adicionarFuncionario(String nome, String cargo, double salario) {
        if (contadorFunc < funcionarios.length) {
            funcionarios[contadorFunc] = new Funcionario(nome, cargo, salario);
            contadorFunc++;
            System.out.println("Funcionário " + nome + " adicionado com sucesso.");
        } else {
            System.out.println("Erro: Limite de funcionários atingido.");
        }
    }

    // Exibe a lista de funcionários atual
    public void exibirFuncionarios() {
        System.out.println("\n--- Lista de Funcionários ---");
        for (int i = 0; i < contadorFunc; i++) {
            System.out.println("Nome: " + funcionarios[i].getNome() + " | Cargo: " + funcionarios[i].getCargo());
        }
    }

    // Calcula a soma de todos os salários
    public void calcularFolhaSalarial() {
        double total = 0;
        for (int i = 0; i < contadorFunc; i++) {
            total += funcionarios[i].getSalario();
        }
        System.out.println("\nTotal da Folha Salarial: R$ " + total);
    }
}