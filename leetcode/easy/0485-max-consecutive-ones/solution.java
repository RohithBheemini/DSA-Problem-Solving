class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int cnt=0; int lco=0;
        int mid=0;
        if(nums.length==0) return 0;
        if(nums.length==1){
            if(nums[0]==0) return 0;
            else return 1;
        }
        if(nums.length==2){
            if(nums[0]==0 || nums[1]==0){
                if(nums[0]==0 && nums[1]==0) return 0;
                else return 1;
            }
            else return 2;
        }
        for(int i=0;i<nums.length;i++){
            if(cnt>lco) lco=cnt;
            if(nums[i]==0){
                if(mid!=0) cnt=mid;
                mid=0;
                }
            if(nums[i]==1) mid++;
        }
        if(mid>cnt) return mid;
        return lco;
    }
}