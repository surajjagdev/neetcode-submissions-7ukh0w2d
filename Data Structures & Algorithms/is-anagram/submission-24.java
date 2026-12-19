class Solution {
    int charCode(Character c) {
        return c - 'a';
    }

    void initializeArray(ArrayList<Integer> l1) {
        for(int i = 0; i < 26; i++) {
            l1.add(0);
        }
    }

    public boolean isAnagram(String s, String t) {
        ArrayList<Integer> arr1 = new ArrayList<>(26);
        ArrayList<Integer> arr2 = new ArrayList<>(26);

        initializeArray(arr1);
        initializeArray(arr2);

        for(int i = 0; i < s.length(); i++) {
            int c = charCode(s.charAt(i));
            Integer currValue = arr1.get(c);
            currValue++;
            arr1.set(c, currValue);
        }
        for(int i = 0; i < t.length(); i++) {
            int c = charCode(t.charAt(i));
            Integer currValue = arr2.get(c);
            currValue++;
            arr2.set(c, currValue);
        }

        // compare both arrays
        for(int i = 0; i < 26; i++) {
            if (!arr1.get(i).equals(arr2.get(i))) {
                return false;
            }
        }

        return true;
    }
}
