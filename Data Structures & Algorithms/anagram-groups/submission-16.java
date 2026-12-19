class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> mp = new HashMap<>();

        for(int i = 0; i < strs.length; i++) {
            String word = strs[i];
            int[] counts = new int[26];

            for(int j = 0; j < word.length(); j++) {
                int c = word.charAt(j) - 'a';
                counts[c]++;
            }

            // create a key out of it
            StringBuilder sb = new StringBuilder();

            for(int j = 0; j < counts.length; j++) {
                sb.append(counts[j]);
                if(j < 25) {
                    sb.append(",");
                }
            }

            String key = sb.toString();

            // does our hash map already have this key ?
            if(mp.get(key) == null) {
                mp.put(key, new ArrayList<>());
            }

            List<String> vals = mp.get(key);
            vals.add(word);

            mp.put(key, vals);
        }

        return new ArrayList<>(mp.values());
    }
}
