package UnitTesting;

//+ Big Header
//= Header
// normal Text
//; out commented code
//! Important stuff
//? Open questions

// Recommended to install the plugin "Better Comments"
// go to settings search for better comments and add 2 new versions one //=(cyan, underlined) for headers and //+(orange, underlined) for big headers and //;(a bit lighter gray) for code

public class Prime {

    //+ Unit Testing

    //= Testing a method with JUnit
    // The method is a normal method that gets tested by a separate test class
    //! static so the method can be called without creating an object of Prime

    //= Prime check logic
    // returns true if candidate is a prime number, otherwise false
    //! 1 is handled separately because the loop would return true for it
    //? negative numbers and 0 are not handled

    static boolean isPrime(int candidate) {

        //= 1 is not a prime number
        if (candidate == 1) {
            return false;
        } else {
            //= try every divisor from 2 up to candidate - 1
            for (int i = 2; i < candidate; i++) {
                //! if a divisor is found the number is not prime
                if (candidate % i == 0) {
                    return false;
                }
            }
            //= no divisor found -> candidate is prime
            return true;
        }
    }
}
