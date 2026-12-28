class Solution {

    public int solution(String ineq, String eq, int n, int m) {
        boolean isLess = (ineq.charAt(0) == '<');
        boolean equal = (eq.charAt(0) == '=');

        boolean result;
        if (isLess) {
            result = equal ? (n <= m) : (n < m);
        } else {
            result = equal ? (n >= m) : (n > m);
        }

        return result ? 1 : 0;
    }
}