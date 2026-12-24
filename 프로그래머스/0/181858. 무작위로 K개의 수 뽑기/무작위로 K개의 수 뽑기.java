import java.util.Arrays;

class Solution {

    public int[] solution(int[] arr, int k) {
        int[] answer = new int[k];
        Arrays.fill(answer, -1);

        boolean[] visited = new boolean[100_001];
        int count = 0;

        for (int num : arr) {
            if (!visited[num]) {
                visited[num] = true;
                answer[count++] = num;

                if (count == k) {
                    break;
                }
            }
        }

        return answer;
    }
}