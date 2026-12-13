class Solution {
    public String removeOuterParentheses(String s) {
        int l=0;
        String s1="";
        int c0=0;
        int c1=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                c0++;
            }
            if(s.charAt(i)==')'){
                c1++;
            }
            if(c0==c1){
                s1+=s.substring(l+1,i);
                l=i+1;
            }
        }
        return s1;
    }
}