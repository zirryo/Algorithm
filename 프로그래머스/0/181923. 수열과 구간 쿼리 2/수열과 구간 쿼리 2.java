class Solution {

    public int[] solution(int[] arr, int[][] queries) {
        int qLen = queries.length;
        int[] answer = new int[qLen];

        for (int q = 0; q < qLen; q++) {
            int s = queries[q][0];
            int e = queries[q][1];
            int k = queries[q][2];

            int min = Integer.MAX_VALUE;

            for (int i = s; i <= e; i++) {
                int val = arr[i];
                if (val > k && val < min) {
                    min = val;
                }
            }

            answer[q] = (min == Integer.MAX_VALUE) ? -1 : min;
        }

        return answer;
    }
}