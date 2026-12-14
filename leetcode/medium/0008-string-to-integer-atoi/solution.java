class Solution {
    public int myAtoi(String s) {
        long num=0;
        boolean flag=false;
        boolean numflag=false;
        int positive=1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' '){
                if(numflag==true || flag==true) break;
                else continue;
            }
            if(s.charAt(i)=='-'){
                if(flag==false && numflag==false){
                positive=0;
                flag=true;
                continue;
                }
                else{
                    break;
                }
            }
            if(s.charAt(i)=='+'){
                if(flag==false && numflag==false){
                positive=1;
                flag=true;
                continue;
                }
                else{ break;}
            }
            if(s.charAt(i)<'0' || s.charAt(i)>'9'){
               if(numflag==true) break;
               else return 0;
            }
            else{
                numflag=true;
                int n=s.charAt(i)-'0';
                long limit = (positive == 1)? Integer.MAX_VALUE: -(long) Integer.MIN_VALUE;
                if(num > limit / 10 ||(num == limit / 10 && n > limit % 10)) {
                    if(positive == 1) return Integer.MAX_VALUE;
                    else return Integer.MIN_VALUE;
                }
                num=num*10+n;
            }
        }
        if(positive==0){
            return (int)-num;
        } 
        return (int)num;
    }
}