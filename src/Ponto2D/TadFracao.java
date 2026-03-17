package Ponto2D;

public class TadFracao {
    private int numerador;
    private int denominador;

    public TadFracao(int num, int den) {
        if (den == 0) {
            throw new IllegalArgumentException("Denominador não pode ser zero.");
        }

        // Normalização do sinal: mantém o sinal sempre no numerador
        int sinal = (den < 0) ? -1 : 1;
        this.numerador = num * sinal;
        this.denominador = Math.abs(den);

        simplificar();
    }

    // Multiplicação: (a/b) * (c/d) = (ac / bd)
    public TadFracao multiplicar(TadFracao outra) {
        return new TadFracao(
                this.numerador * outra.numerador,
                this.denominador * outra.denominador
        );
    }

    // Divisão: (a/b) / (c/d) = (a/b) * (d/c) = (ad / bc)
    public TadFracao dividir(TadFracao outra) {
        if (outra.numerador == 0) {
            throw new ArithmeticException("Divisão por zero (o numerador da segunda fração é zero).");
        }
        return new TadFracao(
                this.numerador * outra.denominador,
                this.denominador * outra.numerador
        );
    }

    // Igualdade: Compara se os valores simplificados são idênticos
    public boolean equals(TadFracao outra) {
        if (outra == null) return false;
        return this.numerador == outra.numerador &&
                this.denominador == outra.denominador;
    }

    private void simplificar() {
        int divisor = mdc(Math.abs(numerador), Math.abs(denominador));
        this.numerador /= divisor;
        this.denominador /= divisor;
    }

    private int mdc(int a, int b) {
        return (b == 0) ? a : mdc(b, a % b);
    }
}