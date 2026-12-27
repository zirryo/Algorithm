class Solution {

    public String solution(String my_string, int[][] queries) {
        char[] chars = my_string.toCharArray();

        for (int[] query : queries) {
            int left = query[0];
            int right = query[1];

            while (left < right) {
                char temp = chars[left];
                chars[left++] = chars[right];
                chars[right--] = temp;
            }
        }

        return new String(chars);
    }
}