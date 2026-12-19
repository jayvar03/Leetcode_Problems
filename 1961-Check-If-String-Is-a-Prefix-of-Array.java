class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String x = "";
        for(int i = 0; i < words.length; i++) {
            x += words[i];
            if(s.equals(x)) {
                return true;
            }
        }
        return false;
    }
}