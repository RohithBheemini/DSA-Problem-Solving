class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        if(nums.length==0 || nums.length==1) return false;
        HashMap<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(mpp.containsKey(nums[i])){
                if(i-mpp.get(nums[i])<=k) return true;
            }
            mpp.put(nums[i],i);
        }
        return false;
    }
}