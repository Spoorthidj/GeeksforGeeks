class Solution {
    static final long MOD = 1000000007L;
        // Calculate modular exponentiation using binary exponentiation
        long modPow(long base, long exp) {

            long result = 1;

            while (exp > 0) {

                // If exponent is odd, multiply result by base
                if ((exp & 1) == 1) {
                    result = (result * base) % MOD;
                }

                // Square the base
                base = (base * base) % MOD;

                // Divide exponent by 2
                exp = exp / 2;
            }

            return result;
        }
        public int findNthTerm(int n, int[] arr) {

            int k = arr.length;

            // Store previous k terms
            Deque<Long> dq = new ArrayDeque<>();

            // Product of all nonzero elements in the window
            long product = 1;

            // Count elements that are zero modulo MOD
            int zeroCount = 0;

            // Insert initial elements into Deque
            for (long num : arr) {

                num = num % MOD;

                dq.addLast(num);

                if (num == 0) {
                    zeroCount++;
                } else {
                    product = (product * num) % MOD;
                }
            }

            // Calculate terms from index k to n
            for (int i = k; i <= n; i++) {

                // Calculate the new term
                long newTerm = (zeroCount > 0) ? 0 : product;

                // Remove the oldest element
                long outgoing = dq.removeFirst();

                // Remove its contribution from the product
                if (outgoing == 0) {
                    zeroCount--;
                } else {
                    long inverse = modPow(outgoing, MOD - 2);
                    product = (product * inverse) % MOD;
                }

                // Add the newly calculated term
                dq.addLast(newTerm);

                // Update product or zero count
                if (newTerm == 0) {
                    zeroCount++;
                } else {
                    product = (product * newTerm) % MOD;
                }
            }
            // Return the nth term
            return dq.peekLast().intValue();
        }
}