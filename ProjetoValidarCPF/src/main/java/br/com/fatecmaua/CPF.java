package br.com.fatecmaua;

public class CPF {

	private String cpf;

	public CPF(String digitos) {
		this.cpf = digitos;
	}

	public String getDigitos() {
		return cpf;
	}

	public void setDigitos(String digitos) {
		this.cpf = digitos;
	}

	public String validacao(String cpf) {
		if (cpf == null) {
			return "Inválido.";
		}

		cpf = cpf.replaceAll("[^0-9]", "");

		if (cpf.length() != 11) {
			return "Inválido. Digite os caracteres corretamente.";
		}

		if (cpf.chars().distinct().count() == 1) {
			return "Inválido.";
		}

		int soma = 0;
		int peso = 10;
		for (int i = 0; i < 9; i++) {
			int num = (cpf.charAt(i) - '0');
			soma += num * peso--;
		}
		int resto = 11 - (soma % 11);
		char dig10 = (resto == 10 || resto == 11) ? '0' : (char) (resto + '0');

		soma = 0;
		peso = 11;
		for (int i = 0; i < 10; i++) {
			int num = (cpf.charAt(i) - '0');
			soma += num * peso--;
		}
		resto = 11 - (soma % 11);
		char dig11 = (resto == 10 || resto == 11) ? '0' : (char) (resto + '0');

		if (dig10 != cpf.charAt(9) || dig11 != cpf.charAt(10)) {
			return "Inválido. Dígitos verificadores não conferem.";
		}

		return "Válido.";
	}
}