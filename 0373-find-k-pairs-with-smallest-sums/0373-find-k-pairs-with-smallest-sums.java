class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
     PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->{
        int sum1=nums1[a[0]]+nums2[a[1]];
        int sum2=nums1[b[0]]+nums2[b[1]];
        return Integer.compare(sum1,sum2);
     });  
     for(int i=0;i<Math.min(k,nums1.length);i++){
        pq.add(new int[]{i,0});
     }
     List<List<Integer>> ans =new ArrayList<>();
     while(!pq.isEmpty() && ans.size()<k){
      int[] remove =pq.poll();
      int i=remove[0];
      int j=remove[1];
      ans.add(Arrays.asList(nums1[i],nums2[j]));
      if(j+1<nums2.length){
       pq.add(new int[]{i,j+1}); 
      }
     }
     return ans;
    }
}