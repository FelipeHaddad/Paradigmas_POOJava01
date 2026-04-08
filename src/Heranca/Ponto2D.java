package Heranca;

public class Ponto2D {
    private double x,y;
    // inicializa um ponto alocado dinamicamente e iniciliza os campos do ponto
    public Ponto2D() {
        this.x = 0.0;
        this.y = 0.0;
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
    //Somar dois pontos e obtem um terceiro;
    public Ponto2D add(Ponto2D outro){
        // public Ponto2D add( Ponto2D p1, Ponto2D p2)
        return new Ponto2D((this.x + outro.getX()), (this.y + outro.getY()));
    }
    // Multiplicar ambas as coordenadas de um ponto
    public Ponto2D scale(double s){
        return new Ponto2D(this.x * s, this.y * s);
    }
    //Calcular o coeficiente angular de uma reta que passe pelos dois pontos
    public double gradient(Ponto2D outro){
        double xsub = this.x - outro.getX();
        if (xsub==0){return 0.0;}
        else{return Math.abs((this.y - outro.getY())/(this.x - outro.getX()));}
    }
    // calcular a distância de Euclediana entre dois pontos;
    public double eclidian(Ponto2D outro){
        return Math.sqrt(Math.pow(this.x - outro.getX(), 2) + Math.pow(this.y - outro.getY(), 2));
    }
    public double manhattan(Ponto2D outro){
        return (Math.abs(this.x - outro.getX()) + Math.abs(this.y - outro.getY()));
    }
    public boolean sameCoord(Ponto2D outro){
        if(this.x == outro.getX()){return this.y == outro.getY();}
        return false;
    }


}


