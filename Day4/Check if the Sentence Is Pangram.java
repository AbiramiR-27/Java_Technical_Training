class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean[] seen = new boolean[26];
        int count = 0;
        for (int i = 0; i < sentence.length(); i++) {
            int idx = sentence.charAt(i) - 'a';
            if (!seen[idx]) {
                seen[idx] = true;
                count++;
                if (count == 26) return true;
            }
        }
        return false;
    }
}
