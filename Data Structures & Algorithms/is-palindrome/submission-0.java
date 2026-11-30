class Solution {
    public boolean isPalindrome(String s) {
        int i=0, j=s.length()-1;
        while(i<j) {
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);
            if(!isAlphaNum(ch1)) {
                i++;
                continue;
            }
            if(!isAlphaNum(ch2)) {
                j--;
                continue;
            }
            if(Character.toLowerCase(ch1) != Character.toLowerCase(ch2)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    private boolean isAlphaNum(final Character ch) {
        return (ch>='A' && ch<='Z') || (ch>='a' && ch<='z') || (ch>='0' && ch<='9');
    }
}
