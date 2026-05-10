import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tres testes por opcao do menu (1 a 12). Opcoes 5, 6 e 12 usam a mesma conta que o menu (produto/det/area zero). */
class LaboratorioVetoresTest {

    /** Margem para comparar doubles (evita falha por arredondamento do processador). */
    private static final double EPS = 1e-7;

    private LaboratorioVetores lab;

    /** Antes de cada teste, cria um objeto LaboratorioVetores novo para usar nos asserts. */
    @BeforeEach
    void criar() {
        lab = new LaboratorioVetores();
    }

    /** Opcao 1: confere distancia em linha reta horizontal (mesmo y). */
    @Test
    void opcao1_distancia_horizontal() {
        assertEquals(4.0, lab.calcularDistancia(1, 2, 5, 2), EPS);
    }

    /** Opcao 1: confere distancia com triangulo 3-4-5 (pitagoras). */
    @Test
    void opcao1_distancia_pitagoras() {
        assertEquals(5.0, lab.calcularDistancia(0, 0, 3, 4), EPS);
    }

    /** Opcao 1: se os dois pontos coincidem, a distancia deve ser zero. */
    @Test
    void opcao1_distancia_mesmo_ponto() {
        assertEquals(0.0, lab.calcularDistancia(2.5, -1.0, 2.5, -1.0), EPS);
    }

    /** Opcao 2: calcula a coordenada X do ponto medio entre dois x dados. */
    @Test
    void opcao2_medio_x() {
        assertEquals(2.0, lab.calcularPontoMedioX(0, 4), EPS);
    }

    /** Opcao 2: calcula a coordenada Y do ponto medio entre dois y dados. */
    @Test
    void opcao2_medio_y() {
        assertEquals(3.0, lab.calcularPontoMedioY(2, 4), EPS);
    }

    /** Opcao 2: ponto medio com numeros negativos nas duas coordenadas. */
    @Test
    void opcao2_medio_negativos() {
        assertEquals(0.0, lab.calcularPontoMedioX(-3, 3), EPS);
        assertEquals(1.0, lab.calcularPontoMedioY(5, -3), EPS);
    }

    /** Opcao 3: modulo do vetor (3,4), que deve ser 5. */
    @Test
    void opcao3_modulo_345() {
        assertEquals(5.0, lab.calcularModulo(3, 4), EPS);
    }

    /** Opcao 3: vetor na horizontal com comprimento 1 (modulo unitario). */
    @Test
    void opcao3_modulo_unitario() {
        assertEquals(1.0, lab.calcularModulo(-1, 0), EPS);
    }

    /** Opcao 3: vetor nulo tem modulo zero. */
    @Test
    void opcao3_modulo_zero() {
        assertEquals(0.0, lab.calcularModulo(0, 0), EPS);
    }

    /** Opcao 4: vetores perpendiculares (eixo X e eixo Y) tem produto escalar zero. */
    @Test
    void opcao4_produto_ortogonal() {
        assertEquals(0.0, lab.calcularProdutoEscalar(1, 0, 0, 1), EPS);
    }

    /** Opcao 4: produto escalar com valores genericos (2,3) e (4,3). */
    @Test
    void opcao4_produto_valores() {
        assertEquals(17.0, lab.calcularProdutoEscalar(2, 3, 4, 3), EPS);
    }

    /** Opcao 4: dois vetores na mesma direcao (um multiplo do outro). */
    @Test
    void opcao4_produto_paralelos() {
        assertEquals(50.0, lab.calcularProdutoEscalar(3, 4, 6, 8), EPS);
    }

    /** Opcao 5: mesma regra do menu — produto zero indica perpendiculares (vetores dos eixos). */
    @Test
    void opcao5_perpendicular_produto_zero() {
        assertEquals(0.0, lab.calcularProdutoEscalar(1, 0, 0, 2), EPS);
    }

    /** Opcao 5: mesmo vetor duas vezes — produto nao e zero, nao sao perpendiculares no sentido ortogonal. */
    @Test
    void opcao5_nao_perpendicular() {
        assertEquals(1.0, lab.calcularProdutoEscalar(1, 0, 1, 0), EPS);
    }

    /** Opcao 5: outro par com produto escalar zero (perpendiculares). */
    @Test
    void opcao5_outro_perpendicular() {
        assertEquals(0.0, lab.calcularProdutoEscalar(2, 0, 0, -5), EPS);
    }

    /** Opcao 6: determinante zero — vetores paralelos (um multiplo do outro). */
    @Test
    void opcao6_paralelo_det_zero() {
        assertEquals(0.0, lab.calcularDeterminante(2, 4, 1, 2), EPS);
    }

    /** Opcao 6: determinante nao zero — vetores nao paralelos (ex.: eixo X e eixo Y), det = 1. */
    @Test
    void opcao6_nao_paralelo() {
        assertEquals(1.0, lab.calcularDeterminante(1, 0, 0, 1), EPS);
    }

    /** Opcao 6: outro par paralelo pelo mesmo criterio (det = 0). */
    @Test
    void opcao6_paralelo_multiplo() {
        assertEquals(0.0, lab.calcularDeterminante(3, 6, 1, 2), EPS);
    }

    /** Opcao 7: soma das componentes X de dois vetores. */
    @Test
    void opcao7_soma_x() {
        assertEquals(4.0, lab.somarVetoresX(1, 3), EPS);
    }

    /** Opcao 7: soma das componentes Y de dois vetores. */
    @Test
    void opcao7_soma_y() {
        assertEquals(6.0, lab.somarVetoresY(2, 4), EPS);
    }

    /** Opcao 7: soma que se anula (opostos na componente X). */
    @Test
    void opcao7_soma_cancela() {
        assertEquals(0.0, lab.somarVetoresX(-5, 5), EPS);
    }

    /** Opcao 8: subtracao das componentes X (primeiro vetor menos segundo). */
    @Test
    void opcao8_subtrai_x() {
        assertEquals(4.0, lab.subtrairVetoresX(9, 5), EPS);
    }

    /** Opcao 8: subtracao das componentes Y. */
    @Test
    void opcao8_subtrai_y() {
        assertEquals(1.0, lab.subtrairVetoresY(4, 3), EPS);
    }

    /** Opcao 8: subtracao que da zero (componentes iguais). */
    @Test
    void opcao8_subtrai_zero() {
        assertEquals(0.0, lab.subtrairVetoresX(7, 7), EPS);
    }

    /** Opcao 9: multiplica a componente X pelo escalar k. */
    @Test
    void opcao9_escalar_positivo() {
        assertEquals(6.0, lab.multiplicarVetorEscalarX(2, 3), EPS);
    }

    /** Opcao 9: escalar zero zera a componente. */
    @Test
    void opcao9_escalar_zero() {
        assertEquals(0.0, lab.multiplicarVetorEscalarX(9, 0), EPS);
    }

    /** Opcao 9: escalar fracionario (meio) na componente X. */
    @Test
    void opcao9_escalar_fracao() {
        assertEquals(1.5, lab.multiplicarVetorEscalarX(3, 0.5), EPS);
    }

    /** Opcao 10: area do triangulo retangulo com catetos 4 e 3 (area 6). */
    @Test
    void opcao10_area_retangulo() {
        assertEquals(6.0, lab.calcularAreaTriangulo(0, 0, 4, 0, 0, 3), EPS);
    }

    /** Opcao 10: tres pontos em linha reta — area deve ser zero. */
    @Test
    void opcao10_area_colinear() {
        assertEquals(0.0, lab.calcularAreaTriangulo(0, 0, 2, 2, 5, 5), EPS);
    }

    /** Opcao 10: area com tres pontos que formam triangulo qualquer (valor esperado 8,5). */
    @Test
    void opcao10_area_generico() {
        assertEquals(8.5, lab.calcularAreaTriangulo(1, 1, 4, 5, 6, 2), EPS);
    }

    /** Opcao 11: coeficiente angular da reta y = x (inclinacao 1). */
    @Test
    void opcao11_coef_inclinacao_1() {
        assertEquals(1.0, lab.calcularCoeficienteAngular(0, 0, 5, 5), EPS);
    }

    /** Opcao 11: reta horizontal tem coeficiente angular zero. */
    @Test
    void opcao11_coef_horizontal() {
        assertEquals(0.0, lab.calcularCoeficienteAngular(-2, 3, 8, 3), EPS);
    }

    /** Opcao 11: reta que sobe 2 unidades em y para cada 1 em x — coeficiente 2. */
    @Test
    void opcao11_coef_inclinacao_2() {
        assertEquals(2.0, lab.calcularCoeficienteAngular(0, 0, 1, 2), EPS);
    }

    /** Opcao 12: pontos na diagonal y = x — area zero, logo colineares (mesma regra do menu). */
    @Test
    void opcao12_colinear_area_zero() {
        assertEquals(0.0, lab.calcularAreaTriangulo(0, 0, 1, 1, 2, 2), EPS);
    }

    /** Opcao 12: triangulo com vertices (0,0), (4,0), (0,4) — area 8, pontos nao colineares. */
    @Test
    void opcao12_nao_colinear() {
        assertEquals(8.0, lab.calcularAreaTriangulo(0, 0, 4, 0, 0, 4), EPS);
    }

    /** Opcao 12: tres pontos na mesma reta horizontal (y = 3) — area zero. */
    @Test
    void opcao12_colinear_reta_horizontal() {
        assertEquals(0.0, lab.calcularAreaTriangulo(-1, 3, 2, 3, 8, 3), EPS);
    }
}
