class Solution {
    public int lengthOfLastWord(String s) {
        String[] words = s.trim().split("\\s+");

    if (words[0].isEmpty()) {
        return 0;
    }

        return words[words.length - 1].length();
    }
}