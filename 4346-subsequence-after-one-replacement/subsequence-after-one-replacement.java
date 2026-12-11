class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();

        if(n>m){
            return false;
        }

        int ls=0;
        int lr=0;
        int lt=0;

        while(lt<m){
            char ct=t.charAt(lt);
            if(lr<n && s.charAt(lr)==ct){
                lr++;
            }
            if(lr<n){
                lr=Math.max(lr,ls+1);
            }
            if(ls<n && s.charAt(ls)==ct){
                ls++;
            }
            lt++;
        }

        return lr==n;
    }
}