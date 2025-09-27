package br.com.gbaeta.main;

import java.math.BigDecimal;
import java.security.Provider.Service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import br.com.gbaeta.domain.Funcionario;
import br.com.gbaeta.service.FuncionarioService;

public class Principal {

	public static void main(String[] args) {
		DateTimeFormatter formatarData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		BigDecimal salarioMinimo = new BigDecimal("1212.00");
		
		List<Funcionario> funcionarios = new ArrayList<>();
		
		FuncionarioService service = new FuncionarioService();
		
		//3.1 Inserir todos os funcionários
		funcionarios.add(new Funcionario("Maria", LocalDate.parse("18/10/2000", formatarData), new BigDecimal("2009.44"), "Operador"));
		funcionarios.add(new Funcionario("João", LocalDate.parse("12/05/1990", formatarData), new BigDecimal("2284.38"), "Operador"));
		funcionarios.add(new Funcionario("Caio", LocalDate.parse("02/05/1961", formatarData), new BigDecimal("9836.14"), "Coordenador"));
		funcionarios.add(new Funcionario("Miguel", LocalDate.parse("14/10/1988", formatarData), new BigDecimal("19119.88"), "Diretor"));
		funcionarios.add(new Funcionario("Alice", LocalDate.parse("05/01/1995", formatarData), new BigDecimal("2234.68"), "Recepcionista"));
		funcionarios.add(new Funcionario("Heitor", LocalDate.parse("19/11/1999", formatarData), new BigDecimal("1582.72"), "Operador"));
		funcionarios.add(new Funcionario("Arthur", LocalDate.parse("31/03/1993", formatarData), new BigDecimal("4071.84"), "Contador"));
		funcionarios.add(new Funcionario("Laura", LocalDate.parse("08/07/1994", formatarData), new BigDecimal("3017.45"), "Gerente"));
		funcionarios.add(new Funcionario("Heloísa", LocalDate.parse("24/05/2003", formatarData), new BigDecimal("1606.85"), "Eletricista"));
		funcionarios.add(new Funcionario("Helena", LocalDate.parse("02/09/1996", formatarData), new BigDecimal("2799.93"), "Gerente"));
		
		//Imprimir funcionários com todas suas informações com data dd/mm/aaaa e valor numérico formatado com separador de milhar com ponto e decimal com vírgula
		System.out.println("Confirmar incersão da lista completa");
        service.listarFuncionarios(funcionarios);
        System.out.println();
		
        //Remover João
        service.removerFuncionarioPorNome(funcionarios, "João");
        System.out.println("Lista após remoção de João");
        service.listarFuncionarios(funcionarios);
        System.out.println();

        //Aumentar salário em 10%
        service.aumentarSalario(funcionarios, 10);
        System.out.println("Lista após aumento salarial de 10%");
        service.listarFuncionarios(funcionarios);
        System.out.println();
        
        System.out.println("Imprimir por função:");
        service.imprimirPorFuncao(funcionarios);
        System.out.println();

        System.out.println("Imprimir os que fazem aniversário no mês 10 e 12:");
        service.imprimirAniversariantes(funcionarios, 10, 12);
        System.out.println();
        
        System.out.println("Imprimir funcionario com a maior idade:");
        service.imprimirMaisVelho(funcionarios);
        System.out.println();
        
        System.out.println("Imprimir a lista de funcionários por ordem alfabética:");
        service.imprimirOrdemAlfabetica(funcionarios);
        System.out.println();
        
        System.out.println("Imprimir o total dos salários dos funcionarios:");
        service.imprimirTotalSalarios(funcionarios);
        System.out.println();
        
        System.out.println("Imprimir quantos salários mínimos ganha cada funcionário.:");
        service.imprimirSalariosMinimos(funcionarios, salarioMinimo);
        System.out.println();
        
	}

}
