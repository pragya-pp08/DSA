class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>res=new ArrayList<>();
        List<Integer>diary=new ArrayList<>();
        fun(candidates,candidates.length,target,0,res,diary,0);
        return res;
    }
    public void fun(int[]candidates,int n,int target,int idx,List<List<Integer>>res,List<Integer>diary,int sum){
        if(idx==n){
            if(sum==target){
                res.add(new ArrayList<>(diary));
            }
            return;
        }
        fun(candidates,n,target,idx+1,res,diary,sum); //nahi lena hai aage wali index pe badho
        if(sum+candidates[idx]<=target){  //same idx element ko baar baar le sakte until target
            diary.add(candidates[idx]);
            sum=sum+candidates[idx];
            fun(candidates,n,target,idx,res,diary,sum);
            diary.remove(diary.size()-1);
            sum=sum-candidates[idx];
        }
        return;

    }
}