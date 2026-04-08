package relacionamentoEntreClasses;

// Classe A (Circulo)
public class Circulo {
    // atributos para definir o circulo
    private double raio;
    private Ponto2D centro;

    // associacao por agregacao
    public Circulo (double raio, Ponto2D centro) {
        this.raio = raio;
        this.centro = centro;
    }
    // associacao por composicao
    public Circulo (double raio) {
        this.raio = raio;
        this.centro = new Ponto2D(0.0,0.0);
    }

    // funcao que verifica se um Ponto2D está contido no Circulo
    boolean contains(Ponto2D ponto){
        return ((ponto.eclidian(this.centro)) <= this.raio);
    }
}
