package relacionamentoEntreClasses;

// javac -g teste_lista_ponto.java Ponto2D.java listaPonto.java

public class teste_lista_ponto{
    static void test_assert(boolean expr, String msg) {
        if (!expr) {
            StackTraceElement[] stack = Thread.currentThread().getStackTrace();

            StackTraceElement caller = stack[2]; // quem chamou test_assert

            System.out.println(
                    "[FALHA] " + msg +
                            " em " + caller.getFileName() +
                            ":" + caller.getLineNumber() +
                            " metodo: " + caller.getMethodName()
            );
            System.exit(1); // PARA O TESTE SE FALHAR
        }

    }
    static void test_create_lista() {
        listaPonto pontos = new listaPonto(10);
        test_assert(pontos.quantidade() == 0,"Erro na verificacao da quantidade, deveria ter 0 pontos validos na container");
        pontos.adiciona(new Ponto2D(0,0));
        pontos.adiciona(new Ponto2D(10,10));
        pontos.adiciona(new Ponto2D(20,20));
        test_assert(pontos.quantidade() == 3,"Erro na verificacao da quantidade, deveria ter 3 pontos validos na container");

        test_assert(pontos.getPonto(3)==null,"Informado posicao invalida, deveria retornar null!");
        test_assert(pontos.getPonto(0)!=null,"Informado posicao valida, deveria retornar um Ponto2D!");
    }
    static void test_add_busca() {
        listaPonto lista = new listaPonto(5);
        Ponto2D p1 = new Ponto2D(1, 1);
        Ponto2D p2 = new Ponto2D(2, 2);

        lista.adiciona(p1);
        lista.adiciona(p2);

//        // Teste de busca (deve retornar o índice) [cite: 117]
//        test_assert(lista.busca(p1) == 0, "Erro: p1 deveria estar no indice 0");
//        test_assert(lista.busca(p2) == 1, "Erro: p2 deveria estar no indice 1");
//
//        // Teste de busca por ponto inexistente (deve retornar -1) [cite: 118]
//        Ponto2D pInexistente = new Ponto2D(99, 99);
//        test_assert(lista.busca(pInexistente) == -1, "Erro: busca por ponto inexistente deveria retornar -1");
    }

    static void test_add_posicao() {
        listaPonto lista = new listaPonto(10);
        lista.adiciona(new Ponto2D(0, 0)); // indice 0
        lista.adiciona(new Ponto2D(2, 2)); // indice 1

        // Adicionando no meio (deve deslocar o (2,2) para o indice 2)
        Ponto2D pNovo = new Ponto2D(1, 1);
        lista.adiciona(pNovo, 1);

        test_assert(lista.quantidade() == 3, "Quantidade deveria ser 3 apos insercao no meio");
//        test_assert(lista.busca(pNovo) == 1, "O novo ponto deveria estar no indice 1");
        test_assert(lista.getPonto(2).getX() == 2, "O ponto antigo (2,2) deveria ter sido deslocado para o indice 2");
    }

    static void test_remove() {
        listaPonto lista = new listaPonto(5);
        Ponto2D p0 = new Ponto2D(0, 0);
        Ponto2D p1 = new Ponto2D(1, 1);
        Ponto2D p2 = new Ponto2D(2, 2);

        lista.adiciona(p0);
        lista.adiciona(p1);
        lista.adiciona(p2);

        // Removendo do meio (deve fechar o buraco deslocando p2 para o indice 1) [cite: 121]
//        Ponto2D removido = lista.remove(1);

//        test_assert(removido == p1, "O ponto retornado na remocao deve ser o p1");
//        test_assert(lista.quantidade() == 2, "Quantidade deveria ser 2 apos remocao");
//        test_assert(lista.busca(p2) == 1, "O ponto p2 deveria ter ocupado o buraco no indice 1");
        test_assert(lista.getPonto(2) == null, "A ultima posicao ocupada antes deve ser null agora");
    }

    public static void main(String[] args) {
        System.out.println("Executando testes ...");
        System.out.println("================\n");

        test_create_lista();
        System.out.println("test_create_lista [PASS]");

        test_add_busca();
        System.out.println("test_add_busca [PASS]");

        test_add_posicao();
        System.out.println("test_add_posicao [PASS]");

        test_remove();
        System.out.println("test_remove [PASS]");

        System.out.println("\n================");
        System.out.println("TODOS TESTES PASS");
    }
}
