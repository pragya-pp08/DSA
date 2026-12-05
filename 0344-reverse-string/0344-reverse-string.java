class Solution {
    public void reverseString(char[] s) {
         fun(s,0,s.length-1);
    }
    public void fun(char[]s, int low,int high){
        int n=high-low+1;
        if(n==0||n==1){
            return;
        }
        char temp=s[low];
        s[low]=s[high];
        s[high]=temp;
        fun(s,low+1,high-1);
    }
    
}