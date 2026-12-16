class Solution {
    public int[] plusOne(int[] digits) {
        int n=digits.length;
        int num=0;
        int digit1=0;
        int digit2=0;
        if(digits[n-1]<9){
            digits[n-1]+=1;
            return digits;
        }
        for(int i=n-1;i>0;i--){
            if(digits[i]<9){
                digits[i]+=1;
                return digits;
            }
            else{
                digits[i]=0;
            }
        }
        if(digits[0]!=9){
            digits[0]+=1;
            return digits;
        }
        int[] arr=new int[n+1];
        arr[0]=1;
        arr[1]=0;
        for(int j=2;j<=n;j++){
            arr[j]=digits[j-1];
        }
        return arr;
    }
}