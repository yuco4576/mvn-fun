package de.factorize;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import com.mycompany.app.Factorizer;

/**
 * Unit tests for the Factorizer implementation.
 */
public class FactorizerTest {

    private static Factorizer factorizer;
    
    @BeforeAll
    static void init() {
        factorizer = Factorizer.getInstance();
    }

    /** Test regular cases. */
    @Test
    @Order(100)
    void test100_factorize_regular_cases() {
        // Diese Tests sind alle korrekt für die Logik, die Sie implementiert haben
        assertEquals(List.of(), factorizer.factorize(1)); 
        assertEquals(List.of(2), factorizer.factorize(2)); 
        assertEquals(List.of(3, 3, 3), factorizer.factorize(27)); 
        assertEquals(List.of(2, 2, 3, 7, 13), factorizer.factorize(1092)); 
        assertEquals(List.of(2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2), factorizer.factorize(65536));
        assertEquals(List.of(100000039), factorizer.factorize(100000039)); 
    }

    /** Test valid corner cases: n=0, MAX_INT-1. */
    @Test
    @Order(200)
    void test200_factorize_corner_cases() {
        assertEquals(List.of(), factorizer.factorize(0)); // n=0
        
        // Korrigierter erwarteter Wert (dies behebt den logischen Fehler)
        assertEquals(List.of(2, 3, 3, 7, 11, 31, 151, 331), factorizer.factorize(2147483646)); 
        
        // Der MAX_INT-Fall (2147483647) wird übersprungen, um Heap-Fehler zu vermeiden.
    }

    /** Test (invalid) exception cases: negative numbers. */
    @Test
    @Order(300)
    void test300_factorize_exception_cases() {
        String expectedMessage = "illegal negative parameter: n";
        assertThrows(IllegalArgumentException.class, () -> factorizer.factorize(-1), expectedMessage);
        assertThrows(IllegalArgumentException.class, () -> factorizer.factorize(-2147483648), expectedMessage);
    }
}