import java.util.Arrays;

class Solution {

    public String solution(String s) {
        char[] chars = s.toCharArray();

        Arrays.sort(chars);

        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }

        return new String(chars);
    }
}