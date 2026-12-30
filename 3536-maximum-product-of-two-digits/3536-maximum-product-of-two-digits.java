class Solution {
    public int maxProduct(int n) {
      ArrayList<Integer>diary=new ArrayList<>();
      while(n>0){
        int digit=n%10;
        n=n/10;
        diary.add(digit);
      } 
      int max=0;
      for(int i=0;i<diary.size();i++){
        for(int j=i+1;j<diary.size();j++){
            max=Math.max(max,diary.get(i)*diary.get(j));
        }
      } 
      return max;
    }
}