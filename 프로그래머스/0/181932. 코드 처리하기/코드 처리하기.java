class Solution {

    public String solution(String code) {
        StringBuilder ret = new StringBuilder();
        int mode = 0;

        for (int idx = 0; idx < code.length(); idx++) {
            char ch = code.charAt(idx);

            if (ch == '1') {
                mode ^= 1;
            } else if ((idx & 1) == mode) {
                ret.append(ch);
            }
        }

        return ret.length() == 0 ? "EMPTY" : ret.toString();
    }
}