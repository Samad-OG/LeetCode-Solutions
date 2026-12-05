class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            int len = sb.length();
            if (len > 0) {
                char top = sb.charAt(len - 1);
                int diff = Math.abs(current - top);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(len - 1);
                    continue;
                }
            }
            sb.append(current);
        }
        return sb.toString();
    }
}
