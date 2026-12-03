class Solution {

    public long solution(int r1, int r2) {
        long quadrantCount = 0L;

        long r1Square = (long) r1 * r1;
        long r2Square = (long) r2 * r2;

        for (long x = 1; x <= r2; x++) {
            long xSquare = x * x;

            long maxY = (long) Math.floor(Math.sqrt(r2Square - xSquare));
            long minY = (x < r1) ? (long) Math.ceil(Math.sqrt(r1Square - xSquare)) : 0L;

            quadrantCount += (maxY - minY + 1);
        }

        return quadrantCount * 4L;
    }
}