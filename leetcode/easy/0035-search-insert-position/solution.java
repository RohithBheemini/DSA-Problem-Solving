class Solution {
    public int searchInsert(int[] nums, int target) {
        if(nums.length==0) return -1;
        int low =0;
        int high=nums.length-1;
        while(low<high){
            int mid = low+(high-low)/2;
            
            if(mid==target){
                return mid;
            }
            if(mid>target){
                high=mid-1;
            }
            if(mid<target){
                low=mid+1;
            }
        }
        return low+1;
    }
}