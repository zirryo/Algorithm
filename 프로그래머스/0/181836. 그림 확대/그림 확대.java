class Solution {

    public String[] solution(String[] picture, int k) {
        int rows = picture.length;
        int cols = picture[0].length();

        String[] answer = new String[rows * k];
        StringBuilder sb = new StringBuilder(cols * k);
        int writeIdx = 0;

        for (int r = 0; r < rows; r++) {
            sb.setLength(0);
            String row = picture[r];

            for (int c = 0; c < cols; c++) {
                char pixel = row.charAt(c);
                for (int repeat = 0; repeat < k; repeat++) {
                    sb.append(pixel);
                }
            }

            String expandedRow = sb.toString();
            for (int repeat = 0; repeat < k; repeat++) {
                answer[writeIdx++] = expandedRow;
            }
        }

        return answer;
    }
}