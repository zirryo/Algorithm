class Solution {
    private int conditionCount;
    private int[] friend1;
    private int[] friend2;
    private char[] operator;
    private int[] targetDist;
    private int[] pos;
    private boolean[] used;
    private int validWays;

    public int solution(int n, String[] data) {
        conditionCount = n;
        friend1 = new int[n];
        friend2 = new int[n];
        operator = new char[n];
        targetDist = new int[n];

        for (int i = 0; i < n; i++) {
            String cond = data[i];
            friend1[i] = getFriendId(cond.charAt(0));
            friend2[i] = getFriendId(cond.charAt(2));
            operator[i] = cond.charAt(3);
            targetDist[i] = cond.charAt(4) - '0';
        }

        pos = new int[8];
        used = new boolean[8];
        validWays = 0;

        dfs(0);

        return validWays;
    }

    private void dfs(int depth) {
        if (depth == 8) {
            if (isAllSatisfied()) {
                validWays++;
            }
            return;
        }

        for (int id = 0; id < 8; id++) {
            if (!used[id]) {
                used[id] = true;
                pos[id] = depth;
                dfs(depth + 1);
                used[id] = false;
            }
        }
    }

    private boolean isAllSatisfied() {
        for (int i = 0; i < conditionCount; i++) {
            int actualDist = Math.abs(pos[friend1[i]] - pos[friend2[i]]) - 1;
            int required = targetDist[i];
            char op = operator[i];

            if (op == '=') {
                if (actualDist != required) {
                    return false;
                }
            } else if (op == '<') {
                if (actualDist >= required) {
                    return false;
                }
            } else if (op == '>') {
                if (actualDist <= required) {
                    return false;
                }
            }
        }
        return true;
    }

    private int getFriendId(char ch) {
        switch (ch) {
            case 'A': return 0;
            case 'C': return 1;
            case 'F': return 2;
            case 'J': return 3;
            case 'M': return 4;
            case 'N': return 5;
            case 'R': return 6;
            case 'T': return 7;
            default:  return -1;
        }
    }
}