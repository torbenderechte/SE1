package UnitTesting;

//+ Big Header
//= Header
// normal Text
//; out commented code
//! Important stuff
//? Open questions

// Recommended to install the plugin "Better Comments"
// go to settings search for better comments and add 2 new versions one //=(cyan, underlined) for headers and //+(orange, underlined) for big headers and //;(a bit lighter gray) for code

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

//+ Unit Testing with JUnit
//= Test class for Prime
// test folder structure mirrors the src folder (src/UnitTesting -> test/UnitTesting)
//! JUnit 5 dependency is in pom.xml with scope "test"
//! test classes do not need public, package-private is enough for JUnit 5

//= Imports used in this file
//; import org.junit.jupiter.api.Test;                      -> marks a method as a test
//; import org.junit.jupiter.api.Assertions;                -> Assertions.assertFalse/assertTrue
//; import static org.junit.jupiter.api.Assertions.*;       -> allows assertFalse/assertTrue without Assertions prefix
//; import org.junit.jupiter.api.DisplayName;               -> custom name shown in test report (not used yet)
//; import org.junit.jupiter.params.ParameterizedTest;      -> run one test with multiple inputs (not used yet)
//; import org.junit.jupiter.params.provider.ValueSource;   -> provides the input values for ParameterizedTest (not used yet)

class PrimeTest {

    //+ Syntax to write a test

    //= @Test marks a method as a test case
    //= Assertions check the expected result
    //; Assertions.assertFalse(actual, "message on failure");
    //; Assertions.assertTrue(actual, "message on failure");
    //! The test fails if the assertion does not hold, the message is shown on failure

    //+ Test cases

    //= Test 1: numbers that are NOT prime must return false
    // tests 1 and even/composite numbers
    //? negative numbers and 0 are not tested
    @Test
   void test_1_IsNotPrime() {

        //= non-prime numbers return false
        Assertions.assertFalse(Prime.isPrime(1), "1 is not a prime number");
        Assertions.assertFalse(Prime.isPrime(4), "4 is not a prime number");
        Assertions.assertFalse(Prime.isPrime(6), "6 is not a prime number");
        Assertions.assertFalse(Prime.isPrime(8), "8 is not a prime number");
        Assertions.assertFalse(Prime.isPrime(9), "9 is not a prime number");
        Assertions.assertFalse(Prime.isPrime(10), "10 is not a prime number");
        Assertions.assertFalse(Prime.isPrime(12), "12 is not a prime number");
   }

   //= Test 2: numbers that ARE prime must return true
   @Test
    void testIsPrime() {
        //= prime numbers return true
        Assertions.assertTrue(Prime.isPrime(2), "2 is a prime number");
        Assertions.assertTrue(Prime.isPrime(3), "3 is a prime number");
        Assertions.assertTrue(Prime.isPrime(5), "5 is a prime number");
        Assertions.assertTrue(Prime.isPrime(7), "7 is a prime number");
        Assertions.assertTrue(Prime.isPrime(11), "11 is a prime number");
   }
}
