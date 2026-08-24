package br.com.fatecmaua.dsm.exercicio04;

public class Debito extends Pagamento {
    public Debito(double valorOriginal) {
        super(valorOriginal);
    }

    @Override
    public double calcularValorFinal() {
        return valorOriginal * 0.95; // 5% de desconto
    }

    @Override
    public String getNomeForma() {
        return "Cartão de Débito (5% de desconto)";
    }
}