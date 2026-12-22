package UnitTesting;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PrimeTest {

    private final Prime prime = new Prime();

    @ParameterizedTest
    @ValueSource(ints = {2, 3, 5, 7, 11, 13, 17, 19, 23, 97})
    @DisplayName("Primzahlen werden als prim erkannt")
    void returnsTrueForPrimes(int candidate) {
        assertTrue(prime.isPrime(candidate));
    }

    @ParameterizedTest
    @ValueSource(ints = {-7, -1, 0, 1, 4, 6, 8, 9, 10, 15, 21, 25, 100})
    @DisplayName("Nicht-Primzahlen und Zahlen kleiner 2 werden als nicht prim erkannt")
    void returnsFalseForNonPrimes(int candidate) {
        assertFalse(prime.isPrime(candidate));
    }

    @Test
    @DisplayName("Grosse Primzahl wird als prim erkannt")
    void recognizesLargePrime() {
        assertTrue(prime.isPrime(1_000_003));
    }

    @Test
    @DisplayName("Grosse zusammengesetzte Zahl wird als nicht prim erkannt")
    void recognizesLargeComposite() {
        assertFalse(prime.isPrime(1_000_000));
    }
}
