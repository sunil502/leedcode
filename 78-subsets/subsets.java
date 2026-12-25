class Solution {

    private void func(int ind,int[] arr,int n,List<Integer> ds,List<List<Integer>>subset){
        if(ind==n){
            subset.add(new ArrayList<>(ds));
            return;
        }

        // pick the element
        ds.add(arr[ind]);
        func(ind+1,arr,n,ds,subset);
        // don't pick element
        ds.remove(ds.size() - 1);
        func(ind+1,arr,n,ds,subset);

    }

    public List<List<Integer>> subsets(int[] nums) {
        int n=nums.length;
        List<List<Integer>> subset=new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        func(0,nums,n,ds,subset);
        
        return subset;
    }
}