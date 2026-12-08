class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        if (m > n) {
            return false;
        }

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];

        // Populate counts for s1 and the first window of size m in s2
        for (int i = 0; i < m; i++) {
            s1Count[s1.charAt(i) - 'a']++;
            windowCount[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(s1Count, windowCount)) {
            return true;
        }

        // Slide the window across s2 one character at a time
        for (int right = m; right < n; right++) {
            windowCount[s2.charAt(right) - 'a']++;
            windowCount[s2.charAt(right - m) - 'a']--;

            if (Arrays.equals(s1Count, windowCount)) {
                return true;
            }
        }

        return false;
    }
}