class Solution {
    public int[] plusOne(int[] digits) {
        int n=digits.length;
        if(digits[n-1]<9){
            digits[n-1]+=1;
            return digits;
        }
        if(digits[0]!=9){
            int i=0;
        int num=0;
        while(i<n){
            num=num*10+digits[i];
            i++;
        }
        num++;
        while(num>0 && n>0){
            digits[n]=num%10;
            num/=10;
            n--;
        }
        return digits;
        } 
        int[] arr=new int[n+1];
        if(digits[0]==9){ 
        int i=0;
        int num=0;
        while(i<n){
            num=num*10+digits[i];
            i++;
        }
        num++;
        while(num>=0 && n>=0){
            arr[n]=num%10;
            num/=10;
            n--;
        }
        }
        return arr;
    }
}