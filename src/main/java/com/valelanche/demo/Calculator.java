package com.valelanche.demo;

/**
 * Classe simples para a atividade: fácil de testar e com casos de borda.
 * Pense nela como um utilitário do ValeLanche (ex.: regras de cálculo).
 */
public class Calculator {

    public int add(int a, int b) {
        return Math.addExact(a, b);
    }

    public int subtract(int a, int b) {
        return Math.subtractExact(a, b);
    }

    public int multiply(int a, int b) {
        return Math.multiplyExact(a, b);
    }

    public int divide(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("Divisor não pode ser zero");
        return a / b; // divisão inteira
    }

    /**
     * Exemplo de regra com bordas (simula regra de negócio).
     * Aplica desconto percentual (0..100). Retorna valor final arredondado para baixo.
     */
    public int applyDiscount(int value, int percent) {
        if (value < 0) throw new IllegalArgumentException("Valor não pode ser negativo");
        if (percent < 0 || percent > 100) throw new IllegalArgumentException("Percentual inválido");
        return value - (value * percent / 100);
    }
}
