package com.mycompany.app;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class FactorizerImpl implements Factorizer {

    // Singleton Pattern Implementierung (unverändert)
    private FactorizerImpl() {}
    private static class LazyHolder {
        private static final FactorizerImpl INSTANCE = new FactorizerImpl();
    }
    static Factorizer getInstance() {
        return LazyHolder.INSTANCE;
    }

    @Override
    public List<Integer> factorize(Integer n) {
        // [WICHTIG]: Fügt den Fix für die Unit Tests (negative Zahlen) hinzu
        if (n == null || n < 0) {
            throw new IllegalArgumentException("illegal negative parameter: n");
        }
        if (n <= 1) {
            return List.of();
        }

        int number = n;
        List<Integer> factors = new ArrayList<>();
        
        // Handle factor 2
        while (number % 2 == 0) {
            factors.add(2);
            number /= 2;
        }

        // Handle odd factors
        for (int i = 3; i <= Math.sqrt(number); i += 2) {
            while (number % i == 0) {
                factors.add(i);
                number /= i;
            }
        }

        // Handle the remaining prime number
        if (number > 2) {
            factors.add(number);
        }

        return factors;
    }

    @Override
    public void run(String[] args) {
        // Implementierung des Stream-Processing, wie in der Aufgabe verlangt
        Stream.of(args)
            .map(Integer::parseInt)
            .forEach(n -> {
                List<Integer> factors = factorize(n);
                boolean isPrime = factors.size() == 1 && factors.get(0).equals(n);
                String isPrimeTag = isPrime ? " (prime number)" : "";
                
                System.out.println(
                    String.format(" - n=%d -> %s%s", n, factors, isPrimeTag));
            });
    }
}