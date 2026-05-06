class Solution {
    public static String encode(List<String> strs) {
        String res = "";
        for (String str : strs) {
            res += str.length() + "#" + str;
        }

        return res;
    }

    public static List<String> decode(String str) {
        List<String> strs = new ArrayList<>();
        int i = 0;
        
        while (i<str.length()) {
            int j = i;
            //find "#"
            while (str.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(str.substring(i, j));
            //Remove past #
            i = j + 1;
            strs.add(str.substring(i, i + length));
            i += length;
        }
        return strs;
    }
}
