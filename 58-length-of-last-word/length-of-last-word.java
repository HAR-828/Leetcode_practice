class Solution {
    public int lengthOfLastWord(String s) {
        String s1=s.trim();
        String[] str=s.split(" ");
        int length = str.length;

        String word = str[length-1];
        return word.length();
        
    }
}