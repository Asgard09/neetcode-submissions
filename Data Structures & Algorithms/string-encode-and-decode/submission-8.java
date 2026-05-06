class Solution {

    public String encode(List<String> strs) {
        String encodeStr = "";
        for (String str : strs) {
            int len = str.length();
            encodeStr += len + "#" + str;
        }

        System.out.println(encodeStr);
        return encodeStr;
    } 

    public List<String> decode(String str) {
        List<String> decodeStrs = new ArrayList<>();
        int startOfSection = 0;
        
        while(startOfSection < str.length()) {
            int delimiterIndex = startOfSection;
            while(str.charAt(delimiterIndex) != '#') {
                delimiterIndex++;
            }

            int length = Integer.parseInt(str.substring(startOfSection, delimiterIndex));

            int contentStart = delimiterIndex + 1;
            int contentEnd = contentStart + length;
            
            String originalString = str.substring(contentStart, contentEnd);
            decodeStrs.add(originalString);

            startOfSection = contentEnd;
        }

        return decodeStrs;
    }
}
