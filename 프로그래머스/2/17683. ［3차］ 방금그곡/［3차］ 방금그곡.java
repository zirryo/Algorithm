class Solution {

    public String solution(String m, String[] musicinfos) {
        String targetMelody = normalizeSheet(m);

        String bestTitle = "(None)";
        int maxPlayTime = -1;

        for (String info : musicinfos) {
            String[] parts = info.split(",");
            int startMinutes = toMinutes(parts[0]);
            int endMinutes = toMinutes(parts[1]);
            int playTime = endMinutes - startMinutes;

            if (playTime <= maxPlayTime) {
                continue;
            }

            String title = parts[2];
            String normalizedSheet = normalizeSheet(parts[3]);
            int sheetLen = normalizedSheet.length();

            StringBuilder playedMelody = new StringBuilder(playTime);
            for (int i = 0; i < playTime; i++) {
                playedMelody.append(normalizedSheet.charAt(i % sheetLen));
            }

            if (playedMelody.toString().contains(targetMelody)) {
                maxPlayTime = playTime;
                bestTitle = title;
            }
        }

        return bestTitle;
    }

    private String normalizeSheet(String sheet) {
        int len = sheet.length();
        StringBuilder sb = new StringBuilder(len);

        for (int i = 0; i < len; i++) {
            char note = sheet.charAt(i);
            if (i + 1 < len && sheet.charAt(i + 1) == '#') {
                sb.append(Character.toLowerCase(note));
                i++;
            } else {
                sb.append(note);
            }
        }

        return sb.toString();
    }

    private int toMinutes(String time) {
        int hour = (time.charAt(0) - '0') * 10 + (time.charAt(1) - '0');
        int minute = (time.charAt(3) - '0') * 10 + (time.charAt(4) - '0');
        return hour * 60 + minute;
    }
}