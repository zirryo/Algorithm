class Solution {

    public String solution(int q, int r, String code) {
        int len = code.length();
        int capacity = (len - 1 - r) / q + 1;
        StringBuilder sb = new StringBuilder(capacity);

        for (int i = r; i < len; i += q) {
            sb.append(code.charAt(i));
        }

        return sb.toString();
    }
}