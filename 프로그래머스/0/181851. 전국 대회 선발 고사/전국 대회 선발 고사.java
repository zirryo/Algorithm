import java.util.Arrays;

class Solution {

    public int solution(int[] rank, boolean[] attendance) {
        int n = rank.length;
        int[] stuRank = new int[n + 1];
        Arrays.fill(stuRank, -1);

        for (int i = 0; i < n; i++) {
            if (attendance[i]) {
                stuRank[rank[i]] = i;
            }
        }

        int[] selected = new int[3];
        int count = 0;
        for (int r = 1; r <= n && count < 3; r++) {
            if (stuRank[r] != -1) {
                selected[count++] = stuRank[r];
            }
        }

        return 10000 * selected[0] + 100 * selected[1] + selected[2];
    }
}