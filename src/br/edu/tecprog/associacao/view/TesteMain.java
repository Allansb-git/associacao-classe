package br.edu.tecprog.associacao.view;

import br.edu.tecprog.associacao.model.*;

public class TesteMain {

	public static void main(String[] args) {
		Empresa minhaEmpresa = new Empresa("Tech Solutions");

		// Adicionando funcionários
		minhaEmpresa.adicionarFuncionario("Ana Silva", "Desenvolvedora", 5000.0);
		minhaEmpresa.adicionarFuncionario("Carlos Souza", "Designer", 3500.0);
		minhaEmpresa.adicionarFuncionario("Beatriz Luz", "Gerente", 8000.0);

		// Exibindo dados
		minhaEmpresa.exibirFuncionarios();

		// Calculando gastos
		minhaEmpresa.calcularFolhaSalarial();
	}
}
