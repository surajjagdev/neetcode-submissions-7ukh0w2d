class Solution {

    public String encode(List<String> strs) {
        // we can loop the string array. Then we can start with #, followed by length of the string. 
        // then add the string
        StringBuilder sb = new StringBuilder();

        for(String s: strs) {
            int len = s.length();
            sb.append(String.format("%d#%s", len, s));
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        int n = str.length();
        
        while(i < n) {
            StringBuilder currLen = new StringBuilder();
            StringBuilder word = new StringBuilder();
            // keep skipping till next character is not #
            while(i < n && str.charAt(i) != '#') {
                currLen.append(str.charAt(i++));
            }

            if(!(i < n)) {
                break;
            }

            // current character is #, so skip it
            i++;

            // convert this string length into an int
            int len = Integer.parseInt(currLen.toString());

            for(int j = i; j < i + len; j++) {
                word.append(str.charAt(j));
            }

            i += len;
            res.add(word.toString());
        }

        return res;
    }
}
