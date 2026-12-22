class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (pattern.length() != words.length) {
            return false;
        }
        String[] map = new String[26];
        for (int i = 0; i < pattern.length(); i++) {
            int idx = pattern.charAt(i) - 'a';
            String word = words[i];
            if (map[idx] == null) {
                for (int j = 0; j < 26; j++) {
                    if (word.equals(map[j])) {
                        return false;
                    }
                }
                map[idx] = word;
            } else if (!map[idx].equals(word)) {
                return false;
            }
        }

        return true;
    }
}
