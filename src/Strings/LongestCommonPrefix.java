package Strings;

public class LongestCommonPrefix {
    // 14. Longest Common Prefix
    public String longestCommonPrefix(String[] strs) {
        int ind = 0;
        String res = strs[0];
        for (int i = 0; i < res.length(); i++) {
            for (int j = 1; j < strs.length; j++) {
                if (strs[j].length() <= ind || strs[j].charAt(ind) != res.charAt(ind)) {
                    return res.substring(0, ind);
                }
            }
            ind++;
        }
        return res;
    }

}
