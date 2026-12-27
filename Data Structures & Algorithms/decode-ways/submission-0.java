class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int arr[] = new int[n+1];
        arr[0] = 1;
        if(s.charAt(0)!='0') {
            arr[1] = 1;
        }
        for(int i=2; i<=n; i++) {
            if(s.charAt(i-1)!='0') {
                arr[i] = arr[i-1];
            }
            int two = 10*(s.charAt(i-2)-'0')+(s.charAt(i-1)-'0');
            if(two>=10 && two <=26) {
                arr[i] += arr[i-2];
            }
        }
        return arr[n];
    }
}
