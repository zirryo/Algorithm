class Solution {

    public int[] solution(int[] prices) {
        int n = prices.length;
        int[] answer = new int[n];
        int[] indexStack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            while (top >= 0 && prices[indexStack[top]] > prices[i]) {
                int pastIndex = indexStack[top--];
                answer[pastIndex] = i - pastIndex;
            }
            indexStack[++top] = i;
        }

        int lastIndex = n - 1;
        while (top >= 0) {
            int remainingIndex = indexStack[top--];
            answer[remainingIndex] = lastIndex - remainingIndex;
        }

        return answer;
    }
}