package relacionamentoEntreClasses;

public class listaPonto{
    private Ponto2D pontos[];
    public listaPonto (int N) {
        pontos = new Ponto2D[N];
    }
    public void adiciona(Ponto2D p){
        for (int i = 0; i < pontos.length; i++){
            if (pontos[i] == null){
                pontos[i] = p;
                return;
            }
        }
        System.out.println("Ponto não pode ser adicionado! Lista cheia");
    }
    public void adiciona(Ponto2D p, int i){

    }
    public Ponto2D getPonto(int pos) {
        return pontos[pos];
    }
//    public int busca(Ponto2D p){
//
//    }
//    public Ponto2D remove(int i){
//
//    }
    public int quantidade(){
        int contador = 0;
        for (int i = 0; i < pontos.length; i++){
            if (pontos[i] != null){contador++;}
        }
        return contador;
    }
}

