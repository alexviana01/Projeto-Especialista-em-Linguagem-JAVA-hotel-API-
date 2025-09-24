package br.com.minhaempresa.hotel.utils;

/**
 * Esta classe representa uma calculadora simples com as quatro operações básicas.
 * Foi criada como parte da resolução do Exercício 1 e 3.
 */
public class Calculadora {

    /**
     * Adiciona dois números inteiros.
     *
     * @param a o primeiro número.
     * @param b o segundo número.
     * @return a soma de a e b.
     */
    public int adicionar(int a, int b) {
        return a + b;
    }

    /**
     * Subtrai dois números inteiros.
     *
     * @param a o primeiro número.
     * @param b o segundo número.
     * @return a diferença entre a e b.
     */
    public int subtrair(int a, int b) {
        return a - b;
    }

    /**
     * Multiplica dois números inteiros.
     *
     * @param a o primeiro número.
     * @param b o segundo número.
     * @return o produto de a e b.
     */
    public int multiplicar(int a, int b) {
        return a * b;
    }

    /**
     * Divide dois números inteiros.
     *
     * @param a o dividendo.
     * @param b o divisor.
     * @return o resultado da divisão de a por b.
     * @throws IllegalArgumentException se o divisor for zero.
     */
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida.");
        }
        return a / b;
    }
}