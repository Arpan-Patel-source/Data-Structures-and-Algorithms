class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        int targetLen = s.length();

        for (String word : words) {
            sb.append(word);

            if (sb.length() > targetLen) {
                return false;
            }

            if (sb.length() == targetLen) {
                return sb.toString().equals(s);
            }
        }

        return false;
    }
}
