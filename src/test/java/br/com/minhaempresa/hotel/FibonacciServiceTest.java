package br.com.minhaempresa.hotel;

import br.com.minhaempresa.hotel.services.FibonacciService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FibonacciServiceTest {

    private final FibonacciService fibonacciService = new FibonacciService();

    @Test
    void testCalcularFibonacciComZero() {
        assertEquals(0, fibonacciService.calcular(0));
    }

    @Test
    void testCalcularFibonacciComUm() {
        assertEquals(1, fibonacciService.calcular(1));
    }

    @Test
    void testCalcularFibonacciComNumeroPositivo() {
        assertEquals(55, fibonacciService.calcular(10));
    }

    @Test
    void testCalcularFibonacciComNumeroNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            fibonacciService.calcular(-1);
        });
    }
}
