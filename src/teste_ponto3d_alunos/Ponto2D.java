package teste_ponto3d_alunos;

public class Ponto2D {
    private double x,y;
    // inicializa um ponto alocado dinamicamente e iniciliza os campos do ponto
    public Ponto2D(){
        this.x = 0;
        this.y = 0;
    }
    public Ponto2D(double x, double y){
        this.x = x;
        this.y = y;
    }
    // Retornar os valores das componentes x
    public double getX(){
        return this.x;
    }
    // Retornar os valores das componentes y
    public double getY(){
        return this.y;
    }

    // Calcular distância Euclidiana
    public double distance(Ponto2D outro){
        return Math.sqrt(Math.pow((this.x - outro.x),2)+Math.pow((this.y - outro.y),2));

    }
    @Override
    public String toString() {
        return "(" + this.x + "," + this.y + ")";
    }
    @Override
    public boolean equals(Object obj) {
        // 1. Verifica se os objetos ocupam o mesmo endereço de memória
        if (this == obj) return true;

        // 2. Verifica se o objeto passado é nulo
        if (obj == null) return false;

        // 3. Verifica se os objetos pertencem à mesma classe
        if (getClass() != obj.getClass()) return false;

        // 4. Faz o "cast" para Ponto2D para podermos comparar os atributos
        Ponto2D outro = (Ponto2D) obj;

        // 5. Compara as coordenadas x e y
        return Double.compare(this.x, outro.x) == 0 && Double.compare(this.y, outro.y) == 0;
    }

}


