class Solution {
    public int mySqrt(int x) {
        int l=0;
        int r=x/2;
        int mid=1;
        if(x==0) return 0;
        if(x==1) return 1;
        while(l<=r){
            mid=l+(r-l)/2;
            if((long)mid*mid==x){
                return mid;
            }
            else if((long)mid*mid>x){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return r;
    }
}