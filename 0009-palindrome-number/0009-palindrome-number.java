class Solution {
    public boolean isPalindrome(int x) {
      String s=String.valueOf(x);
      return fun(s,s.length()-1,0);  
    }
    public boolean fun(String s,int high,int low){
        int len=high-low+1;
        if(len==0||len==1){
            return true;
        }
        if(s.charAt(high)!=s.charAt(low)){
            return false;
        }
        return fun(s,high-1,low+1);
    }
}