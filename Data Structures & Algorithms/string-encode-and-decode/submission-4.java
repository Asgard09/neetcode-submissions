class Solution {

    public String encode(List<String> strs) {
        String str = "";

        for(String s : strs){
            str += s.length() + "#" + s;
        }

        return str;
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        int j = 0;
        for (int i = 0; i<str.length();){
            while(str.charAt(j) != '#')
                j++;
            
            int length = Integer.parseInt(str.substring(i,j));

            ans.add(str.substring(j+1, j+1+length));

            i = j + 1 + length;
            j = j + 1 +length;
        }

        return ans;
    }
}
