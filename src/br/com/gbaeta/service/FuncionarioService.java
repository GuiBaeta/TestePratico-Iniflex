package br.com.gbaeta.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import br.com.gbaeta.domain.Funcionario;

public class FuncionarioService {

	// Remover funcionário pelo nome
	public void removerFuncionarioPorNome(List<Funcionario> funcionarios, String nome) {
		List<Funcionario> paraRemover = new ArrayList<>();
		for (Funcionario f : funcionarios) {
			if (f.getNome().equalsIgnoreCase(nome)) {
				paraRemover.add(f);
			}
		}
		funcionarios.removeAll(paraRemover);
	}

	// Aumentar salário em percentual
	public void aumentarSalario(List<Funcionario> funcionarios, double percentual) {
		for (Funcionario f : funcionarios) {
			BigDecimal novoSalario = f.getSalario().multiply(BigDecimal.valueOf(1 + percentual / 100));
			f.setSalario(novoSalario);
		}
	}

	// Listar todos
	public void listarFuncionarios(List<Funcionario> funcionarios) {
		for (Funcionario f : funcionarios) {
			System.out.println(f);
		}
	}

	// Agrupar por função
	public Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> funcionarios) {
		Map<String, List<Funcionario>> map = new HashMap<>();
		for (Funcionario f : funcionarios) {
			String funcao = f.getFuncao();
			if (!map.containsKey(funcao)) {
				map.put(funcao, new ArrayList<>());
			}
			map.get(funcao).add(f);
		}
		return map;
	}

	// Imprimir agrupados por função
	public void imprimirPorFuncao(List<Funcionario> funcionarios) {
		Map<String, List<Funcionario>> map = agruparPorFuncao(funcionarios);
		for (String funcao : map.keySet()) {
			System.out.println("Função: " + funcao);
			for (Funcionario f : map.get(funcao)) {
				System.out.println(f);
			}
			System.out.println();
		}
	}

	// Imprimir aniversariantes dos meses
	public void imprimirAniversariantes(List<Funcionario> funcionarios, int... meses) {
		Set<Integer> mesesSet = new HashSet<>();
		for (int m : meses) {
			mesesSet.add(m);
		}

		for (Funcionario f : funcionarios) {
			int mes = f.getDataNascimento().getMonthValue();
			if (mesesSet.contains(mes)) {
				System.out.println(f);
			}
		}
	}

	// Funcionário com maior idade
	public void imprimirMaisVelho(List<Funcionario> funcionarios) {
		if (funcionarios.isEmpty()) {
			System.out.println("Não há funcionários na lista.");
			return;
		}

		Funcionario maisVelho = funcionarios.get(0);
		for (Funcionario f : funcionarios) {
			if (f.getDataNascimento().isBefore(maisVelho.getDataNascimento())) {
				maisVelho = f;
			}
		}

		int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
		System.out.println("Funcionário mais velho: " + maisVelho.getNome() + ", Idade: " + idade);
	}

	// Imprimir lista por ordem alfabética
	public void imprimirOrdemAlfabetica(List<Funcionario> funcionarios) {
        List<Funcionario> copia = new ArrayList<>(funcionarios);
        Collections.sort(copia, new Comparator<Funcionario>() {
            @Override
            public int compare(Funcionario f1, Funcionario f2) {
                return f1.getNome().compareToIgnoreCase(f2.getNome());
            }
        });

        for (Funcionario f : copia) {
            System.out.println(f);
        }
    }

	// Total dos salários
	public void imprimirTotalSalarios(List<Funcionario> funcionarios) {
        BigDecimal total = BigDecimal.ZERO;
        for (Funcionario f : funcionarios) {
            total = total.add(f.getSalario());
        }
        System.out.println("Total dos salários: R$ " + total);
    }

	// Quantos salários mínimos ganha cada funcionário
	public void imprimirSalariosMinimos(List<Funcionario> funcionarios, BigDecimal salarioMinimo) {
        for (Funcionario f : funcionarios) {
            BigDecimal qtd = f.getSalario().divide(salarioMinimo, 2, BigDecimal.ROUND_HALF_UP);
            System.out.println(f.getNome() + " ganha " + qtd + " salários mínimos.");
        }
    }
	
}
