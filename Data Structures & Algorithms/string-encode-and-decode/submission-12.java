class Solution {

    public String encode(List<String> strs) {
        StringBuilder decodeStr = new StringBuilder();
        for (String str : strs) {
            decodeStr.append(str.length()).append("#").append(str);
        }

        System.out.println(decodeStr.toString());
        return decodeStr.toString();
    }

    public List<String> decode(String str) {
        List<String> decode = new ArrayList<>();
        int startSection = 0;

        while (startSection < str.length()) {
            int deligaterIndex = startSection;
            while (str.charAt(deligaterIndex) != '#') deligaterIndex++;
            int len = Integer.parseInt(str.substring(startSection, deligaterIndex));
            int start = deligaterIndex + 1;
            int end = start + len;
            decode.add(str.substring(start, end));
            startSection = end;
        }

        return decode;
    }
}
