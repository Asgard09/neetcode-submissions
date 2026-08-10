class Solution {
    public static boolean isAnagram(String s, String t) {
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();

        for (char a : s.toCharArray()) {
            sMap.put(a, sMap.getOrDefault(a, 0) + 1);
        }

        for (char b : t.toCharArray()) {
            tMap.put(b, tMap.getOrDefault(b, 0) + 1);
        }

        if (sMap.equals(tMap)) return true;

        return false;
    }
}
