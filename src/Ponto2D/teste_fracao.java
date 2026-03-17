package Ponto2D;

public class teste_fracao {

    static void test_assert(boolean expr, String msg) {
        if (!expr) {
            StackTraceElement[] stack = Thread.currentThread().getStackTrace();
            StackTraceElement caller = stack[2];
            System.out.println(
                    "[FALHA] " + msg +
                            " em " + caller.getFileName() +
                            ":" + caller.getLineNumber() +
                            " metodo: " + caller.getMethodName()
            );
            System.exit(1);
        }
    }

    // Testa criação, simplificação automática e normalização de sinal
    static void test_criacao_e_simplificacao() {
        // Teste de simplificação: 2/4 deve virar 1/2
        TadFracao f1 = new TadFracao(2, 4);
        // Para testar os valores internos, você precisaria de getters ou usar o equals
        test_assert(f1.equals(new TadFracao(1, 2)), "Erro: 2/4 deveria ser igual a 1/2");

        // Teste de sinal: 1/-2 deve virar -1/2
        TadFracao f2 = new TadFracao(1, -2);
        TadFracao f3 = new TadFracao(-1, 2);
        test_assert(f2.equals(f3), "Erro na normalização do sinal negativo");
    }

    static void test_multiplicacao() {
        TadFracao f1 = new TadFracao(1, 2);
        TadFracao f2 = new TadFracao(2, 3);
        TadFracao res = f1.multiplicar(f2); // 2/6 -> 1/3

        test_assert(res.equals(new TadFracao(1, 3)), "Erro na multiplicação: 1/2 * 2/3 != 1/3");
    }

    static void test_divisao() {
        TadFracao f1 = new TadFracao(3, 4);
        TadFracao f2 = new TadFracao(1, 2);
        TadFracao res = f1.dividir(f2); // (3/4) * (2/1) = 6/4 -> 3/2

        test_assert(res.equals(new TadFracao(3, 2)), "Erro na divisão: 3/4 / 1/2 != 3/2");
    }

    static void test_igualdade() {
        TadFracao f1 = new TadFracao(5, 10);
        TadFracao f2 = new TadFracao(1, 2);
        TadFracao f3 = new TadFracao(2, 3);

        test_assert(f1.equals(f2), "Erro: 5/10 deveria ser igual a 1/2");
        test_assert(!f1.equals(f3), "Erro: 1/2 não deveria ser igual a 2/3");
        test_assert(!f1.equals(null), "Erro: igualdade com null deve ser falsa");
    }

    static void test_excecoes() {
        // Testar denominador zero na criação
        try {
            new TadFracao(1, 0);
            test_assert(false, "Erro: Deveria ter lançado exceção para denominador zero");
        } catch (IllegalArgumentException e) {
            // Sucesso: a exceção foi lançada
        }

        // Testar divisão por zero (dividindo por uma fração que vale zero)
        try {
            TadFracao f1 = new TadFracao(1, 2);
            TadFracao fZero = new TadFracao(0, 5);
            f1.dividir(fZero);
            test_assert(false, "Erro: Deveria ter lançado exceção ao dividir por zero");
        } catch (ArithmeticException e) {
            // Sucesso: a exceção foi lançada
        }
    }

    public static void main(String[] args) {
        System.out.println("Executando testes TAD Fracao ...");
        System.out.println("================");

        test_criacao_e_simplificacao();
        System.out.println("test_criacao_e_simplificacao [PASS]");

        test_multiplicacao();
        System.out.println("test_multiplicacao [PASS]");

        test_divisao();
        System.out.println("test_divisao [PASS]");

        test_igualdade();
        System.out.println("test_igualdade [PASS]");

        test_excecoes();
        System.out.println("test_excecoes [PASS]");

        System.out.println("================");
        System.out.println("TODOS TESTES FRACAO PASS");
    }
}