class Solution {
    public List<List<Integer>> permute(int[] nums) {
        ArrayList<Integer>diary=new ArrayList<>();
        List<List<Integer>>res=new ArrayList<>();
        boolean[] vis = new boolean[nums.length];
        fun(nums.length,0,nums,diary,res,vis);
        return res;
        
    }
    public void fun(int n,int idx,int[]nums,ArrayList<Integer>diary,List<List<Integer>>res,boolean[] vis){
        if(idx==n){
            res.add(new ArrayList<>(diary));
            return;
        }
        for(int i=0;i<n;i++){
            if(!vis[i]){
                diary.add(nums[i]);
                vis[i]=true;
                fun(n,idx+1,nums,diary,res,vis);
            diary.remove(diary.size()-1);
            vis[i]=false;

            }
            
        }
        return;


    }
}