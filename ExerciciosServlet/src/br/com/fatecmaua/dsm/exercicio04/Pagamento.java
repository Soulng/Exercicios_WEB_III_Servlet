package br.com.fatecmaua.dsm.exercicio04;

public abstract class Pagamento {
	protected double valorOriginal;

    public Pagamento(double valorOriginal) {
        this.valorOriginal = valorOriginal;
    }

    // Método que cada filho vai calcular do seu jeito
    public abstract double calcularValorFinal();

    public abstract String getNomeForma();

    public double getValorOriginal() {
        return valorOriginal;
    }
}
