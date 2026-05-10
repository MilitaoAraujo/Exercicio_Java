import java.util.Scanner;

/** Laboratorio de vetores e geometria analitica no plano: menu no console e metodos de calculo. */
public class LaboratorioVetores {

    /** Le numeros digitados pelo usuario no teclado. */
    private Scanner entrada;

    /** Cria o leitor ligado a entrada padrao (teclado). */
    public LaboratorioVetores() {
        entrada = new Scanner(System.in);
    }

    /** Mostra o titulo do menu e todas as opcoes disponiveis (1 a 12 e 0 para sair). */
    public void exibirMenu() {
        System.out.println("===== MENU - VETORES E GEOMETRIA ANALITICA =====");
        System.out.println("1 - Calcular distancia entre dois pontos");
        System.out.println("2 - Calcular ponto medio entre dois pontos");
        System.out.println("3 - Calcular modulo de um vetor");
        System.out.println("4 - Calcular produto escalar entre dois vetores");
        System.out.println("5 - Verificar se dois vetores sao perpendiculares");
        System.out.println("6 - Verificar se dois vetores sao paralelos");
        System.out.println("7 - Somar dois vetores");
        System.out.println("8 - Subtrair dois vetores");
        System.out.println("9 - Multiplicar vetor por escalar");
        System.out.println("10 - Calcular area de um triangulo por tres pontos");
        System.out.println("11 - Calcular coeficiente angular de uma reta");
        System.out.println("12 - Verificar se tres pontos sao colineares");
        System.out.println("0 - Sair");
    }

    /** Distancia euclidiana entre os pontos (x1,y1) e (x2,y2). */
    public double calcularDistancia(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }

    /** Coordenada X do ponto medio entre dois pontos (usa so as abscissas). */
    public double calcularPontoMedioX(double x1, double x2) {
        return (x1 + x2) / 2.0;
    }

    /** Coordenada Y do ponto medio entre dois pontos (usa so as ordenadas). */
    public double calcularPontoMedioY(double y1, double y2) {
        return (y1 + y2) / 2.0;
    }

    /** Modulo (norma) do vetor (x, y). */
    public double calcularModulo(double x, double y) {
        return Math.sqrt(x * x + y * y);
    }

    /** Produto escalar entre o vetor (x1,y1) e o vetor (x2,y2). */
    public double calcularProdutoEscalar(double x1, double y1, double x2, double y2) {
        return x1 * x2 + y1 * y2;
    }

    /** Determinante 2x2 com colunas (x1,y1) e (x2,y2); serve para testar paralelismo. */
    public double calcularDeterminante(double x1, double y1, double x2, double y2) {
        return x1 * y2 - y1 * x2;
    }

    /** Area do triangulo dados tres vertices no plano (formula da determinante / 2). */
    public double calcularAreaTriangulo(double x1, double y1, double x2, double y2,
            double x3, double y3) {
        double parte = x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2);
        if (parte < 0) {
            parte = -parte;
        }
        return parte / 2.0;
    }

    /** Coeficiente angular da reta por (x1,y1) e (x2,y2); nao usar se x1 == x2 (reta vertical). */
    public double calcularCoeficienteAngular(double x1, double y1, double x2, double y2) {
        return (y2 - y1) / (x2 - x1);
    }

    /** Imprime se os dois vetores sao perpendiculares (produto escalar igual a zero). */
    public void verificarPerpendicularidade(double x1, double y1, double x2, double y2) {
        double produto = calcularProdutoEscalar(x1, y1, x2, y2);
        if (produto == 0) {
            System.out.println("Os vetores sao perpendiculares.");
        } else {
            System.out.println("Os vetores nao sao perpendiculares.");
        }
    }

    /** Imprime se os dois vetores sao paralelos (determinante igual a zero). */
    public void verificarParalelismo(double x1, double y1, double x2, double y2) {
        double det = calcularDeterminante(x1, y1, x2, y2);
        if (det == 0) {
            System.out.println("Os vetores sao paralelos.");
        } else {
            System.out.println("Os vetores nao sao paralelos.");
        }
    }

    /** Imprime se os tres pontos estao na mesma reta (area do triangulo igual a zero). */
    public void verificarColinearidade(double x1, double y1, double x2, double y2,
            double x3, double y3) {
        double area = calcularAreaTriangulo(x1, y1, x2, y2, x3, y3);
        if (area == 0) {
            System.out.println("Os tres pontos sao colineares.");
        } else {
            System.out.println("Os tres pontos nao sao colineares.");
        }
    }

    /** Soma das componentes X na soma de dois vetores. */
    public double somarVetoresX(double x1, double x2) {
        return x1 + x2;
    }

    /** Soma das componentes Y na soma de dois vetores. */
    public double somarVetoresY(double y1, double y2) {
        return y1 + y2;
    }

    /** Primeira componente do vetor diferenca (v1 - v2) em X. */
    public double subtrairVetoresX(double x1, double x2) {
        return x1 - x2;
    }

    /** Segunda componente do vetor diferenca (v1 - v2) em Y. */
    public double subtrairVetoresY(double y1, double y2) {
        return y1 - y2;
    }

    /** Componente X do vetor multiplicado pelo escalar k. */
    public double multiplicarVetorEscalarX(double x, double k) {
        return k * x;
    }

    /** Componente Y do vetor multiplicado pelo escalar k. */
    public double multiplicarVetorEscalarY(double y, double k) {
        return k * y;
    }

    /**
     * Inicia o programa: repete menu e le a opcao ate o usuario escolher 0 (sair).
     * Usa {@code switch(opcao)} para executar a acao de cada item do menu.
     */
    public static void main(String[] args) {
        LaboratorioVetores programa = new LaboratorioVetores();
        int opcao;

        do {
            programa.exibirMenu();
            System.out.print("Escolha uma opcao: ");
            opcao = programa.entrada.nextInt();

            switch (opcao) {
                case 1:
                    /** Opcao 1: le dois pontos e mostra a distancia entre eles. */
                    System.out.print("x1: ");
                    double x1 = programa.entrada.nextDouble();
                    System.out.print("y1: ");
                    double y1 = programa.entrada.nextDouble();
                    System.out.print("x2: ");
                    double x2 = programa.entrada.nextDouble();
                    System.out.print("y2: ");
                    double y2 = programa.entrada.nextDouble();
                    double d = programa.calcularDistancia(x1, y1, x2, y2);
                    System.out.println("Distancia: " + d);
                    break;
                case 2:
                    /** Opcao 2: le dois pontos e mostra as coordenadas do ponto medio. */
                    System.out.print("x1: ");
                    x1 = programa.entrada.nextDouble();
                    System.out.print("y1: ");
                    y1 = programa.entrada.nextDouble();
                    System.out.print("x2: ");
                    x2 = programa.entrada.nextDouble();
                    System.out.print("y2: ");
                    y2 = programa.entrada.nextDouble();
                    double mx = programa.calcularPontoMedioX(x1, x2);
                    double my = programa.calcularPontoMedioY(y1, y2);
                    System.out.println("Ponto medio: (" + mx + ", " + my + ")");
                    break;
                case 3:
                    /** Opcao 3: le um vetor (x,y) e mostra o modulo. */
                    System.out.print("x: ");
                    double x = programa.entrada.nextDouble();
                    System.out.print("y: ");
                    double y = programa.entrada.nextDouble();
                    double m = programa.calcularModulo(x, y);
                    System.out.println("Modulo: " + m);
                    break;
                case 4:
                    /** Opcao 4: le dois vetores e mostra o produto escalar. */
                    System.out.print("x1: ");
                    x1 = programa.entrada.nextDouble();
                    System.out.print("y1: ");
                    y1 = programa.entrada.nextDouble();
                    System.out.print("x2: ");
                    x2 = programa.entrada.nextDouble();
                    System.out.print("y2: ");
                    y2 = programa.entrada.nextDouble();
                    double p = programa.calcularProdutoEscalar(x1, y1, x2, y2);
                    System.out.println("Produto escalar: " + p);
                    break;
                case 5:
                    /** Opcao 5: le dois vetores e informa se sao perpendiculares. */
                    System.out.print("x1: ");
                    x1 = programa.entrada.nextDouble();
                    System.out.print("y1: ");
                    y1 = programa.entrada.nextDouble();
                    System.out.print("x2: ");
                    x2 = programa.entrada.nextDouble();
                    System.out.print("y2: ");
                    y2 = programa.entrada.nextDouble();
                    programa.verificarPerpendicularidade(x1, y1, x2, y2);
                    break;
                case 6:
                    /** Opcao 6: le dois vetores e informa se sao paralelos. */
                    System.out.print("x1: ");
                    x1 = programa.entrada.nextDouble();
                    System.out.print("y1: ");
                    y1 = programa.entrada.nextDouble();
                    System.out.print("x2: ");
                    x2 = programa.entrada.nextDouble();
                    System.out.print("y2: ");
                    y2 = programa.entrada.nextDouble();
                    programa.verificarParalelismo(x1, y1, x2, y2);
                    break;
                case 7:
                    /** Opcao 7: le dois vetores e mostra o vetor soma. */
                    System.out.print("x1: ");
                    x1 = programa.entrada.nextDouble();
                    System.out.print("y1: ");
                    y1 = programa.entrada.nextDouble();
                    System.out.print("x2: ");
                    x2 = programa.entrada.nextDouble();
                    System.out.print("y2: ");
                    y2 = programa.entrada.nextDouble();
                    double sx = programa.somarVetoresX(x1, x2);
                    double sy = programa.somarVetoresY(y1, y2);
                    System.out.println("Vetor soma: (" + sx + ", " + sy + ")");
                    break;
                case 8:
                    /** Opcao 8: le dois vetores e mostra a diferenca v1 - v2. */
                    System.out.print("x1: ");
                    x1 = programa.entrada.nextDouble();
                    System.out.print("y1: ");
                    y1 = programa.entrada.nextDouble();
                    System.out.print("x2: ");
                    x2 = programa.entrada.nextDouble();
                    System.out.print("y2: ");
                    y2 = programa.entrada.nextDouble();
                    sx = programa.subtrairVetoresX(x1, x2);
                    sy = programa.subtrairVetoresY(y1, y2);
                    System.out.println("Vetor diferenca (v1 - v2): (" + sx + ", " + sy + ")");
                    break;
                case 9:
                    /** Opcao 9: le um vetor e o numero k e mostra k vezes o vetor. */
                    System.out.print("x: ");
                    x = programa.entrada.nextDouble();
                    System.out.print("y: ");
                    y = programa.entrada.nextDouble();
                    System.out.print("k: ");
                    double k = programa.entrada.nextDouble();
                    double rx = programa.multiplicarVetorEscalarX(x, k);
                    double ry = programa.multiplicarVetorEscalarY(y, k);
                    System.out.println("k * vetor: (" + rx + ", " + ry + ")");
                    break;
                case 10:
                    /** Opcao 10: le tres pontos e mostra a area do triangulo. */
                    System.out.print("x1: ");
                    x1 = programa.entrada.nextDouble();
                    System.out.print("y1: ");
                    y1 = programa.entrada.nextDouble();
                    System.out.print("x2: ");
                    x2 = programa.entrada.nextDouble();
                    System.out.print("y2: ");
                    y2 = programa.entrada.nextDouble();
                    System.out.print("x3: ");
                    double x3 = programa.entrada.nextDouble();
                    System.out.print("y3: ");
                    double y3 = programa.entrada.nextDouble();
                    double area = programa.calcularAreaTriangulo(x1, y1, x2, y2, x3, y3);
                    System.out.println("Area do triangulo: " + area);
                    break;
                case 11:
                    /** Opcao 11: le dois pontos da reta; se for vertical avisa, senao mostra o coeficiente angular. */
                    System.out.print("x1: ");
                    x1 = programa.entrada.nextDouble();
                    System.out.print("y1: ");
                    y1 = programa.entrada.nextDouble();
                    System.out.print("x2: ");
                    x2 = programa.entrada.nextDouble();
                    System.out.print("y2: ");
                    y2 = programa.entrada.nextDouble();
                    if (x1 == x2) {
                        System.out.println("Reta vertical; coeficiente angular indefinido.");
                    } else {
                        double coef = programa.calcularCoeficienteAngular(x1, y1, x2, y2);
                        System.out.println("Coeficiente angular: " + coef);
                    }
                    break;
                case 12:
                    /** Opcao 12: le tres pontos e informa se sao colineares. */
                    System.out.print("x1: ");
                    x1 = programa.entrada.nextDouble();
                    System.out.print("y1: ");
                    y1 = programa.entrada.nextDouble();
                    System.out.print("x2: ");
                    x2 = programa.entrada.nextDouble();
                    System.out.print("y2: ");
                    y2 = programa.entrada.nextDouble();
                    System.out.print("x3: ");
                    x3 = programa.entrada.nextDouble();
                    System.out.print("y3: ");
                    y3 = programa.entrada.nextDouble();
                    programa.verificarColinearidade(x1, y1, x2, y2, x3, y3);
                    break;
                case 0:
                    /** Opcao 0: encerra o laco e o programa. */
                    System.out.println("Encerrando o programa. Ate logo!");
                    break;
                default:
                    /** Qualquer outro numero: opcao invalida. */
                    System.out.println("Opcao invalida. Tente novamente.");
                    break;
            }

            /** Linha em branco entre uma execucao e o proximo menu (exceto ao sair). */
            if (opcao != 0) {
                System.out.println();
            }
        } while (opcao != 0);

        programa.entrada.close();
    }
}
