class Solution {
    public int majorityElement(int[] nums) {
        int cnt=0;
        if(nums.length==0) return -1;
        if(nums.length==1) return nums[0];
        HashMap<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(mpp.containsKey(nums[i])){
                int k=mpp.get(nums[i]);
                mpp.put(nums[i],k+1);
                if(k+1>nums.length/2) return nums[i];
            }
            else{
                mpp.put(nums[i],1);
            }
        }
        return -1;
    }
}