class Solution {
    public List<String> generateParenthesis(int n) {
      List<String> res = new ArrayList<>();
      StringBuilder tmp = new StringBuilder();
      fun(n,0,0,res,tmp);
      return res; 
    }
    public void fun(int n,int open,int close,List<String>res,StringBuilder tmp){
        if(close==n && open==n){
            res.add(tmp.toString());
            return;
        }
        if(open<n){
            tmp.append("(");
            fun(n,open+1,close,res,tmp);
            tmp.deleteCharAt(tmp.length()-1);
        }
        if(close<open){
          tmp.append(")");
          fun(n,open,close+1,res,tmp);
          tmp.deleteCharAt(tmp.length()-1);  
        }
        return;

    }
}