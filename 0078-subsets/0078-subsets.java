class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        ArrayList<Integer>temp=new ArrayList<>();
        fun(nums,nums.length,0,temp,ans);
        return ans;
    }
    public void fun(int[] nums,int n,int idx,ArrayList<Integer>temp,List<List<Integer>> ans){
        if(idx==n){
            ans.add(new ArrayList<>(temp));
            return;
        }
        //nahi lenge
        fun(nums,n,idx+1,temp,ans);
        //lenge
        temp.add(nums[idx]);
        fun(nums,n,idx+1,temp,ans);
        temp.remove(temp.size()-1);
        return;
    }
}