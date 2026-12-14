import java.util.*;

class Solution {
    public int[] solution(String[] info, String[] query) {
        List<Integer>[] buckets = new ArrayList[108];
        for (int i = 0; i < 108; i++) {
            buckets[i] = new ArrayList<>();
        }

        for (String record : info) {
            StringTokenizer st = new StringTokenizer(record);
            int lang = encodeLang(st.nextToken());
            int job = encodeJob(st.nextToken());
            int career = encodeCareer(st.nextToken());
            int food = encodeFood(st.nextToken());
            int score = Integer.parseInt(st.nextToken());

            int[] langs = {lang, 3};
            int[] jobs = {job, 2};
            int[] careers = {career, 2};
            int[] foods = {food, 2};

            for (int l : langs) {
                for (int j : jobs) {
                    for (int c : careers) {
                        for (int f : foods) {
                            int idx = ((l * 3 + j) * 3 + c) * 3 + f;
                            buckets[idx].add(score);
                        }
                    }
                }
            }
        }

        for (int i = 0; i < 108; i++) {
            Collections.sort(buckets[i]);
        }

        int[] answer = new int[query.length];
        for (int q = 0; q < query.length; q++) {
            StringTokenizer st = new StringTokenizer(query[q]);
            int lang = encodeLang(st.nextToken());
            st.nextToken();
            int job = encodeJob(st.nextToken());
            st.nextToken();
            int career = encodeCareer(st.nextToken());
            st.nextToken();
            int food = encodeFood(st.nextToken());
            int targetScore = Integer.parseInt(st.nextToken());

            int idx = ((lang * 3 + job) * 3 + career) * 3 + food;
            List<Integer> scores = buckets[idx];

            int firstValidIdx = lowerBound(scores, targetScore);
            answer[q] = scores.size() - firstValidIdx;
        }

        return answer;
    }

    private int lowerBound(List<Integer> list, int target) {
        int left = 0;
        int right = list.size();

        while (left < right) {
            int mid = (left + right) >>> 1;
            if (list.get(mid) >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private int encodeLang(String s) {
        switch (s.charAt(0)) {
            case 'c': return 0; // cpp
            case 'j': return 1; // java
            case 'p': return 2; // python
            default:  return 3; // -
        }
    }

    private int encodeJob(String s) {
        switch (s.charAt(0)) {
            case 'b': return 0; // backend
            case 'f': return 1; // frontend
            default:  return 2; // -
        }
    }

    private int encodeCareer(String s) {
        switch (s.charAt(0)) {
            case 'j': return 0; // junior
            case 's': return 1; // senior
            default:  return 2; // -
        }
    }

    private int encodeFood(String s) {
        switch (s.charAt(0)) {
            case 'c': return 0; // chicken
            case 'p': return 1; // pizza
            default:  return 2; // -
        }
    }
}