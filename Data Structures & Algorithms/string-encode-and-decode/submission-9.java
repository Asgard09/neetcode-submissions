class Solution {

    public String encode(List<String> strs) {
        String encodeStr = "";
        for (String str : strs) {
            int len = str.length();
            encodeStr += len + "#" + str;
        }
        return encodeStr;
    }

    public List<String> decode(String str) {
        List<String> decodeStrs = new ArrayList<>();
        int startSection = 0;
        
        while (startSection < str.length()) {
            int delimiterIndex = startSection;
            while (str.charAt(delimiterIndex) != '#') {
                delimiterIndex++;
            }

            int lengthOfSection = Integer.parseInt(str.substring(startSection, delimiterIndex));
            
            int startIndex = delimiterIndex + 1;
            int endIndex = startIndex + lengthOfSection; 
            String originalContent = str.substring(startIndex, endIndex);

            decodeStrs.add(originalContent);
            startSection = endIndex;
        }

        return decodeStrs;
    }
}
