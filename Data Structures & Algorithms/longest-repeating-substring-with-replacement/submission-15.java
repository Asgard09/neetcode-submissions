class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> freqMap = new HashMap<>();
        int start = 0;
        int maxCount = 0, res = 0;

        for (int end = 0; end < s.length(); end++) {
            freqMap.put(s.charAt(end), freqMap.getOrDefault(s.charAt(end), 0) + 1);
            maxCount = Math.max(maxCount, freqMap.get(s.charAt(end)));

            if((end - start + 1) - maxCount > k){
                freqMap.put(s.charAt(start), freqMap.get(s.charAt(start)) - 1);
                start++;
            }

            res = Math.max(res, end - start + 1);
        }

        return res;
    }
}
