package br.com.minhaempresa.hotel.services;

import org.springframework.stereotype.Service;

@Service
public class FibonacciService {

    /**
     * Calcula o n-ésimo número da sequência de Fibonacci de forma recursiva.
     *
     * @param n O índice do número na sequência (começando em 0).
     * @return O n-ésimo número da sequência de Fibonacci.
     */
    public long calcular(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("O índice não pode ser negativo.");
        }
        if (n <= 1) {
            return n;
        }
        return calcular(n - 1) + calcular(n - 2);
    }
}
