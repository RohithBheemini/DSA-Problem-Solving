class Solution {
    public int firstIndex(int arr[]) {
        // code here
        int l=0;
        int r=arr.length-1;
        int index=-1;
        if(arr.length==0) return -1;
        if(arr.length==1){
            if(arr[0]==1) return 0;
            else return -1;
        }
        while(l<=r){
            int mid=(l+r)/2;
            if(arr[mid]==1){
                index=mid;
                r=mid-1;
            }
            else if(arr[mid]>1){
                return -1;
            }
            else{
                l=mid+1;
            }
        }
        return index;
    }
}