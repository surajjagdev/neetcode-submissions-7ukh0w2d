class Solution {
    public boolean isValid(String s) {
        // go through every char in string s
        ArrayDeque<Character> dq = new ArrayDeque<>();

        for(int i = 0; i < s.length(); i++) {
            // we will add s[i] to a stack iff it is an opening brace
            char curr = s.charAt(i);

            // not a closing brace, so add to stack
            if(curr != ']' && curr != '}' && curr != ')') {
                dq.offerLast(curr);
            } else {
                // it is a closing brace
                if(dq.isEmpty()) {
                    // and empty dq means nothing to close
                    return false;
                }

                // check last brace
                Character last = dq.peekLast();

                // if invalid match, return false;
                if(!((last == '[' && curr == ']') || (last == '{' && curr == '}') || (last == '(' && curr == ')'))) {
                    return false;
                }

                // poll last
                dq.pollLast();
            }
        }

        return dq.isEmpty() ? true : false;
    }
}
