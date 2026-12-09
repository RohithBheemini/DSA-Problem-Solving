class Solution {
    public int searchInsert(int[] nums, int target) {
        if(nums.length==0) return -1;
        if(nums.length==1){
            if(nums[0]==target){return 0;}
            else if(nums[0]>target){return 0;}
            else{return 1;}
        }
        int low =0;
        int high=nums.length-1;
        int mid = low+(high-low)/2;
        while(low<=high){
            mid = low+(high-low)/2;
            
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]>target){
                high=mid-1;
            }
            if(nums[mid]<target){
                low=mid+1;
            }
        }
        if(target>nums[nums.length-1]) return nums.length;
        if(target<nums[0]) return 0;
        if(nums[mid]<target) return mid+1;
        return mid;
    }
}