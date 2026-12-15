package fotistsiou.java.algorithms.classics.primenumbers;

/**
 * Prime Numbers
 * -------------
 * Make a code that displays the 100th prime number.
 */

public class HundredthPrime {
   public static void main(String[] args) {
      System.out.println(nthPrime(100));
   }

   public static int nthPrime(int maxNumber) {
      // The original loop has no result for n < 1, so reject it explicitly
      if (maxNumber < 1) {
         throw new IllegalArgumentException("n must be >= 1, was: " + maxNumber);
      }

      int currentNumber = 2;
      int counter = 0;

      while (counter < maxNumber) {
         boolean isPrime = true;

         // Check if currentNumber is prime, based on the below property of prime numbers:
         // If a number n has no divisors less than or equal to its square root, then it is prime.
         for (int divisor = 2; divisor <= Math.sqrt(currentNumber); divisor++) {
            if (currentNumber % divisor == 0) {
               isPrime = false;
               break;
            }
         }

         // If currentNumber is prime, increment counter
         // If currentNumber is the nth prime, return currentNumber
         if (isPrime) {
            counter++;
            if (counter == maxNumber) {
               return currentNumber;
            }
         }

         // Move to the next number
         currentNumber++;
      }

      // Unreachable: the loop returns as soon as counter == maxNumber
      throw new IllegalStateException("unreachable");
   }
}
