class Solution {
    public void reverseInGroups(int[] arr, int k) {
        // code here
        if(arr.length==0 || arr.length==1) return;
        for(int i=0;i<arr.length;i+=k){
            int l=i;
            int r=i+k-1;
            if(i+k-1>arr.length-1) r=arr.length-1;
            while(l<r){
                int temp=arr[l];
                arr[l]=arr[r];
                arr[r]=temp;
                l++;r--;
            }
        }
    }
}