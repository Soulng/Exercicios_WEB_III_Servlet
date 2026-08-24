package br.com.fatecmaua.dsm.exercicio05;

public class Pessoa {
	private int idade;

    public Pessoa(int idade) {
        this.idade = idade;
    }

    public String getClassificacaoFaixaEtaria() {
        if (idade >= 0 && idade <= 12) {
            return "Criança";
        } else if (idade >= 13 && idade <= 17) {
            return "Adolescente";
        } else if (idade >= 18 && idade <= 59) {
            return "Adulto";
        } else if (idade >= 60) {
            return "Idoso";
        } else {
            return "Idade Inválida";
        }
    }

    public int getIdade() {
        return idade;
    }
}

