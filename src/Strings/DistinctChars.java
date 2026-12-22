package Strings;

public class DistinctChars {

    public int minDeletion(String s, int k) {
        int[] chars = new int[26];
        for (int i = 0; i < s.length(); i++) {
            chars[s.charAt(i) - 'a']++;
        }
        int res = s.length();
        while (k-- > 0) {
            int max = chars[0];
            int ind = 0;
            for (int j = 1; j < 26; j++) {
                if (chars[j] > max) {
                    max = chars[j];
                    ind = j;
                }
            }
            res -= max;
            chars[ind] = 0;
        }
        return res;
    }
}
