package com.mycompany.app;

import java.util.List;
import java.util.stream.Stream;

/**
 * Interface for the Factorizer component.
 */
public interface Factorizer {

    public void run(String[] args);
    public List<Integer> factorize(Integer n);
    
    // Stellt die Verbindung zur Implementierung her (Singleton)
    static Factorizer getInstance() {
        return FactorizerImpl.getInstance();
    }
}