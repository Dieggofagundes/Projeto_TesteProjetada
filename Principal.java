package Teste_Mao_Na_Massa;

	import java.math.BigDecimal;
	import java.text.DecimalFormat;
	import java.text.DecimalFormatSymbols;
	import java.time.LocalDate;
	import java.util.ArrayList;
	import java.util.Comparator;
	import java.util.List;
	import java.util.Map;
	import java.util.stream.Collectors;


public class Principal {

	    public static void main(String[] args) {
	        
	        List<Funcionario> funcionarios = new ArrayList<>();
	        
	        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
	        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
	        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
	        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
	        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
	        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
	        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
	        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
	        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
	        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));
	        
	        
	        funcionarios.removeIf(f -> f.getNome().equals("João"));
	        
	        
	        System.out.println("\n3.3 - Lista de todos os funcionários:");
	        funcionarios.forEach(System.out::println);
	        
	        
	        funcionarios.forEach(f -> f.aumentarSalario(new BigDecimal("0.10")));
	        
	        System.out.println("\n3.4 - Lista de funcionários com aumento de 10%:");
	        funcionarios.forEach(System.out::println);
	        
	        
	        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
	                .collect(Collectors.groupingBy(Funcionario::getFuncao));
	        
	        System.out.println("\n3.6 - Funcionários agrupados por função:");
	        funcionariosPorFuncao.forEach((funcao, lista) -> {
	            System.out.println("\nFunção: " + funcao);
	            lista.forEach(System.out::println);
	        });
	        
	        
	        System.out.println("\n3.8 - Funcionários que fazem aniversário em outubro e dezembro:");
	        funcionarios.stream()
	                .filter(f -> {
	                    int mesAniversario = f.getDataNascimento().getMonthValue();
	                    return mesAniversario == 10 || mesAniversario == 12;
	                })
	                .forEach(System.out::println);
	        
	        
	        Funcionario maisVelho = funcionarios.stream()
	                .max(Comparator.comparing(Funcionario::getIdade))
	                .orElse(null);
	        
	        System.out.println("\n3.9 - Funcionário com maior idade:");
	        if (maisVelho != null) {
	            System.out.println("Nome: " + maisVelho.getNome() + ", Idade: " + maisVelho.getIdade());
	        }
	        
	        
	        System.out.println("\n3.10 - Funcionários por ordem alfabética:");
	        funcionarios.stream()
	                .sorted(Comparator.comparing(Funcionario::getNome))
	                .forEach(System.out::println);
	        
	        BigDecimal totalSalarios = funcionarios.stream()
	                .map(Funcionario::getSalario)
	                .reduce(BigDecimal.ZERO, BigDecimal::add);
	        
	        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
	        symbols.setDecimalSeparator(',');
	        symbols.setGroupingSeparator('.');
	        DecimalFormat formatter = new DecimalFormat("#,##0.00", symbols);
	        
	        System.out.println("\n3.11 - Total dos salários: R$ " + formatter.format(totalSalarios));
	        
	        
	        BigDecimal salarioMinimo = new BigDecimal("1212.00");
	        
	        System.out.println("\n3.12 - Salários mínimos por funcionário:");
	        funcionarios.forEach(f -> {
	            BigDecimal qtdSalariosMinimos = f.getSalariosMinimos(salarioMinimo);
	            System.out.println(f.getNome() + ": " + formatter.format(qtdSalariosMinimos) + " salários mínimos");
	        });
	    }

}
