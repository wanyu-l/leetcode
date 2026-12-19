package Strings;

public class StringPrefixOfArray {
    // 1961. Check If String Is a Prefix of Array
    public boolean isPrefixString(String s, String[] words) {
        if (!s.startsWith(words[0])) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            sb.append(words[i]);
            if (sb.length() >= s.length()) {
                break;
            }
        }
        return sb.toString().equals(s);
    }
}
