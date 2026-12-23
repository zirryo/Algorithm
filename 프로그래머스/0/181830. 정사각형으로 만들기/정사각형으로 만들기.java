class Solution {
    public int[][] solution(int[][] arr) {
        int rows = arr.length;
        int cols = arr[0].length;
        int size = Math.max(rows, cols);

        int[][] answer = new int[size][size];

        for (int r = 0; r < rows; r++) {
            System.arraycopy(arr[r], 0, answer[r], 0, cols);
        }

        return answer;
    }
}