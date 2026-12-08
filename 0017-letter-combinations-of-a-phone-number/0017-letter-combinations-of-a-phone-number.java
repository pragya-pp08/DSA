class Solution {
    public List<String> letterCombinations(String digits) {
        List<String>res=new ArrayList<>();
        StringBuilder diary=new StringBuilder();
          HashMap<Character, String> f = new HashMap<>();
        f.put('2', "abc");
        f.put('3', "def");
        f.put('4', "ghi");
        f.put('5', "jkl");
        f.put('6', "mno");
        f.put('7', "pqrs");
        f.put('8', "tuv");
        f.put('9', "wxyz");
        fun(digits,digits.length(),0,res,diary,f);
        return res;


    }
    public void fun(String digits,int n,int idx,List<String>res,StringBuilder diary, HashMap<Character, String> f){
        if(idx==n){
            res.add(diary.toString());
            return ;
        }
        String choice=f.get(digits.charAt(idx));
        for(int i=0;i<choice.length();i++){
            diary.append(choice.charAt(i));
            fun(digits,n,idx+1,res,diary,f);
            diary.deleteCharAt(diary.length()-1);
        }
        return;
    }
}