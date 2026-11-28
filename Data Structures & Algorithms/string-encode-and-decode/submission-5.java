class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<strs.size(); i++) {
            sb.append("#").append(strs.get(i).length()).append("&").append(strs.get(i));
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> returnList = new LinkedList<>();
        int pos=0;
        while(pos<str.length()) {
            pos++;
            int len=0;
            while(str.charAt(pos)!='&') {
                len = len*10 + (str.charAt(pos)-'0');
                pos++;
            }
            pos++;
            if(len==0) {
                returnList.add("");
            } else {
                returnList.add(str.substring(pos, pos+len));
            }
            pos = pos+len;
        }
        
        return returnList;
    }
}
