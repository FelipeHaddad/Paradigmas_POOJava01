package sobrescrita;


//subclasse
public class B extends A{
    @Override
    public int calcula() { return 2; };
    public int calcula( int x, int y ) { return x+y; };
    public String metodoB() { return "classe B";}
}
