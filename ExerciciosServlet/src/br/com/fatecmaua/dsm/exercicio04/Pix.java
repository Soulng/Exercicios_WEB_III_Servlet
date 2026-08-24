package br.com.fatecmaua.dsm.exercicio04;

public class Pix extends Pagamento {
    public Pix(double valorOriginal) {
        super(valorOriginal);
    }

    @Override
    public double calcularValorFinal() {
        return valorOriginal * 0.90; // 10% de desconto
    }

    @Override
    public String getNomeForma() {
        return "PIX (10% de desconto)";
    }
}
