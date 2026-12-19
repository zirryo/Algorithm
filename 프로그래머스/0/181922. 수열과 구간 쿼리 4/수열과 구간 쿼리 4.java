class Solution {

    public int[] solution(int[] arr, int[][] queries) {
        for (int[] query : queries) {
            int s = query[0];
            int e = query[1];
            int k = query[2];

            if (k == 0) {
                if (s == 0) {
                    arr[0]++;
                }
                continue;
            }

            int rem = s % k;
            int start = (rem == 0) ? s : s + (k - rem);

            for (int i = start; i <= e; i += k) {
                arr[i]++;
            }
        }

        return arr;
    }
}