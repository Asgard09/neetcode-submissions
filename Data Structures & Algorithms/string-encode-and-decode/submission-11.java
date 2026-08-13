class Solution {

    public String encode(List<String> strs) {
        String encodeStr = "";
        for (String str : strs) {
            encodeStr += str.length() + "#" + str;
        }

        System.out.println(encodeStr);
        return encodeStr;
    }

    public List<String> decode(String str) {
        List<String> decodeStr = new ArrayList<>();
        int startSection = 0;

        while (startSection < str.length()) {
            int delimeterIndex = startSection;
            while(str.charAt(delimeterIndex) != '#') {
                delimeterIndex++;
            }

            int len = Integer.parseInt(str.substring(startSection, delimeterIndex));
            System.out.println(len);
            int startIndex = delimeterIndex + 1;
            int endIndex = startIndex + len;

            decodeStr.add(str.substring(startIndex, endIndex));
            System.out.println(str.substring(startIndex, endIndex));
            startSection = endIndex;
        }

        return decodeStr;
    }
}
