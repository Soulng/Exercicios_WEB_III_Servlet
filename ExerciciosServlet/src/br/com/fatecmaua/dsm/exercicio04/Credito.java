package br.com.fatecmaua.dsm.exercicio04;

public class Credito extends Pagamento {
    public Credito(double valorOriginal) {
        super(valorOriginal);
    }

    @Override
    public double calcularValorFinal() {
        return valorOriginal; 
    }

    @Override
    public String getNomeForma() {
        return "Cartão de Crédito (Sem desconto)";
    }
}
