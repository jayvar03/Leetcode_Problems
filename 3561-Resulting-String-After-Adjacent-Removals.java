class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(st.isEmpty()) {
                st.push(ch);
                continue;
            } 

            int val = (ch - '0') - (st.peek() - '0');
            if(val == 1 || val == -1 || Math.abs(val) == 25) {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch : st) {
            sb.append(ch);
        }

        return sb.toString();
    }
}