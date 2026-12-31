class Solution {

    private int findSteps(int n,int count){
        if(n==0) return count;
        if(n%2==0){
            count++;
            return findSteps(n/2,count);
        }else{
            count++;
            return findSteps(n-1,count);
        }
    }

    public int numberOfSteps(int num) {
        return findSteps(num,0);
    }
}