class Solution {
    public int maxDepth(String s) {
        int cnt=0;
        int dep=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                dep++;
            }
            if(s.charAt(i)==')'){
                if(dep>=cnt) cnt=dep;
                dep--;
            }
        }
        return cnt;
    }
}