import java.util.ArrayList;
import java.util.List;

class Solution {

    public String[] solution(String myStr) {
        int len = myStr.length();
        List<String> result = new ArrayList<>();
        int idx = 0;

        for (int i = 0; i < len; i++) {
            if (myStr.charAt(i) <= 'c') {
                if (i > idx) {
                    result.add(myStr.substring(idx, i));
                }
                idx = i + 1;
            }
        }

        if (idx < len) {
            result.add(myStr.substring(idx, len));
        }

        if (result.isEmpty()) {
            return new String[] { "EMPTY" };
        }

        return result.toArray(new String[0]);
    }
}