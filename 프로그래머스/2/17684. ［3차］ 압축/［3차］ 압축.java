import java.util.*;

class Solution {
    public int[] solution(String msg) {
        Map<String, Integer> dict = new HashMap<>(64);
        for (int i = 0; i < 26; i++) {
            dict.put(String.valueOf((char) ('A' + i)), i + 1);
        }

        int nextIndex = 27;
        List<Integer> compressed = new ArrayList<>();
        int len = msg.length();
        int idx = 0;

        while (idx < len) {
            int endIdx = idx + 1;

            while (endIdx <= len && dict.containsKey(msg.substring(idx, endIdx))) {
                endIdx++;
            }

            String w = msg.substring(idx, endIdx - 1);
            compressed.add(dict.get(w));

            if (endIdx <= len) {
                String wc = msg.substring(idx, endIdx);
                dict.put(wc, nextIndex++);
            }

            idx += w.length();
        }

        int[] answer = new int[compressed.size()];
        for (int i = 0; i < compressed.size(); i++) {
            answer[i] = compressed.get(i);
        }
        return answer;
    }
}