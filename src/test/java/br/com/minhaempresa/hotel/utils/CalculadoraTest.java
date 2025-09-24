package br.com.minhaempresa.hotel.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    private final Calculadora calculadora = new Calculadora();

    @Test
    void testAdicionar() {
        assertEquals(5, calculadora.adicionar(2, 3));
        assertEquals(-1, calculadora.adicionar(-2, 1));
        assertEquals(0, calculadora.adicionar(0, 0));
    }

    @Test
    void testSubtrair() {
        assertEquals(-1, calculadora.subtrair(2, 3));
        assertEquals(3, calculadora.subtrair(5, 2));
        assertEquals(0, calculadora.subtrair(2, 2));
    }

    @Test
    void testMultiplicar() {
        assertEquals(6, calculadora.multiplicar(2, 3));
        assertEquals(-6, calculadora.multiplicar(-2, 3));
        assertEquals(0, calculadora.multiplicar(5, 0));
    }

    @Test
    void testDividir() {
        assertEquals(2, calculadora.dividir(6, 3));
        assertEquals(-2, calculadora.dividir(-6, 3));
    }

    @Test
    void testDividirPorZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.dividir(1, 0);
        });
    }
}