package br.com.fatecmaua;

public class Salario {

	private Double salario;
	private Double reajuste;
	private Double novoSalario;
	
	public Salario(Double salario) {
		this.salario = salario;
	}
	
	public Double reajuste(Double salario) {
		
		if (salario <= 2000.00) {
			reajuste = salario * 0.10;
		}
		else if (salario >= 2000.01 && salario <= 5000.00) {
			reajuste = salario * 0.07;
		}
		else {
			reajuste = salario * 0.05;
		}
		
		return reajuste;
	}
	
	public Double calcularReajuste(Double salario) {
		
		if (salario <= 2000.00) {
			reajuste = salario * 0.10;
			novoSalario = salario + reajuste;
		}
		else if (salario >= 2000.01 && salario <= 5000.00) {
			reajuste = salario * 0.07;
			novoSalario = salario + reajuste;
		}
		else {
			reajuste = salario * 0.05;
			novoSalario = salario + reajuste;
		}
		
		return novoSalario;
	}
	
	public Double getSalario() {
		return salario;
	}

	public void setSalario(Double salario) {
		this.salario = salario;
	}
	
	public Double getReajuste() {
		return reajuste;
	}

	public void setReajuste(Double reajuste) {
		this.reajuste = reajuste;
	}
	
	public Double getNovoSalario() {
		return novoSalario;
	}

	public void setNovoSalario(Double novoSalario) {
		this.novoSalario = novoSalario;
	}
}
