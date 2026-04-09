package teste_ponto3d_alunos;

public class Ponto3D extends Ponto2D {
    private double z;

    public Ponto3D (double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    public double getZ() {
        return z;
    }

    public double distance (Ponto3D outro){
        return Math.sqrt(Math.pow((super.getX() - outro.getX()),2) + Math.pow((super.getY() - outro.getY()),2) + Math.pow((this.getZ() - outro.getZ()),2));
    }
    @Override
    public String toString() {
        return "(" + super.getX() + "," + super.getY() + "," + this.getZ() + ")";
    }
    @Override
    public boolean equals(Object obj) {
        // Reaproveita a verificação de classe e nulo da Ponto2D
        // E já verifica se X e Y são iguais
        if (!super.equals(obj)) return false;

        // Se chegou aqui, temos certeza que obj é um Ponto3D (por causa do getClass na super)
        Ponto3D outro = (Ponto3D) obj;
        return Double.compare(this.z, outro.z) == 0;
    }
}
