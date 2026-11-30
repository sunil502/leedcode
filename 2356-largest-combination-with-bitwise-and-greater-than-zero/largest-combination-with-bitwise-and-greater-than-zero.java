class Solution {
    public int largestCombination(int[] candidates) {
        int max=0;
        for(int i=0;i<=24;i++){
            int setBites=0;
            for(int c:candidates){
                setBites += (c>>i) & 1;
            }
            max = Math.max(setBites,max);
        }
        return max;
    }
}