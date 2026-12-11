class Solution {

    public int solution(int n, int k) {
        String kBaseStr = Integer.toString(n, k);

        int primeCount = 0;
        long currentNum = 0L;

        for (int i = 0; i < kBaseStr.length(); i++) {
            char ch = kBaseStr.charAt(i);
            if (ch == '0') {
                if (currentNum > 0L) {
                    if (isPrime(currentNum)) {
                        primeCount++;
                    }
                    currentNum = 0L;
                }
            } else {
                currentNum = currentNum * 10L + (ch - '0');
            }
        }

        if (currentNum > 0L && isPrime(currentNum)) {
            primeCount++;
        }

        return primeCount;
    }

    private boolean isPrime(long num) {
        if (num < 2L) {
            return false;
        }
        if (num == 2L) {
            return true;
        }
        if (num % 2L == 0L) {
            return false;
        }

        for (long i = 3L; i * i <= num; i += 2L) {
            if (num % i == 0L) {
                return false;
            }
        }

        return true;
    }
}