import java.util.Arrays;

class Solution {

    public int[] solution(int l, int r) {
        // 1,000,000 이하에서 '0'과 '5'로만 이루어진 양의 정수는 최대 63개(2^6 - 1)
        int[] buffer = new int[63];
        int count = 0;

        // 이진수 1, 2, 3, ... 를 순회하며 1 -> 5, 0 -> 0으로 매핑 (자동 오름차순)
        for (int i = 1; i < 64; i++) {
            int num = toZeroFiveNumber(i);

            if (num > r) {
                break;
            }
            if (num >= l) {
                buffer[count++] = num;
            }
        }

        if (count == 0) {
            return new int[] { -1 };
        }

        return Arrays.copyOf(buffer, count);
    }

    // 이진수 표현의 각 비트(0, 1)를 십진수 자릿수(0, 5)로 변환
    private int toZeroFiveNumber(int binary) {
        int result = 0;
        int place = 1;

        while (binary > 0) {
            if ((binary & 1) == 1) {
                result += 5 * place;
            }
            place *= 10;
            binary >>= 1;
        }

        return result;
    }
}