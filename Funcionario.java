package Teste_Mao_Na_Massa;


	import java.math.BigDecimal;
	import java.text.DecimalFormat;
	import java.text.DecimalFormatSymbols;
	import java.time.LocalDate;

public class Funcionario extends Pessoa{
	
	    private BigDecimal salario;
	    private String funcao;
	    
	    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
	        super(nome, dataNascimento);
	        this.salario = salario;
	        this.funcao = funcao;
	    }
	    
	    public BigDecimal getSalario() {
	        return salario;
	    }
	    
	    public void setSalario(BigDecimal salario) {
	        this.salario = salario;
	    }
	    
	    public String getFuncao() {
	        return funcao;
	    }
	    
	    public void setFuncao(String funcao) {
	        this.funcao = funcao;
	    }
	    
	    public String getSalarioFormatado() {
	        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
	        symbols.setDecimalSeparator(',');
	        symbols.setGroupingSeparator('.');
	        DecimalFormat formatter = new DecimalFormat("#,##0.00", symbols);
	        return formatter.format(salario);
	    }
	    
	    public void aumentarSalario(BigDecimal percentual) {
	        BigDecimal aumento = salario.multiply(percentual);
	        salario = salario.add(aumento);
	    }
	    
	    public BigDecimal getSalariosMinimos(BigDecimal salarioMinimo) {
	        return salario.divide(salarioMinimo, 2, BigDecimal.ROUND_HALF_UP);
	    }
	    
	    
	    public String toString() {
	        return "Nome: " + getNome() + 
	               ", Data de Nascimento: " + getDataNascimentoFormatada() + 
	               ", Salário: R$ " + getSalarioFormatado() + 
	               ", Função: " + funcao;
	    }
}
	
	
