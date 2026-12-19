class Solution {
    public double extremumRatioSum(int[] nums) {
        if(nums.length==0) return -1;
        if(nums.length==1) return 1;
        int k=1;
        double sum=0;
        while(k<=nums.length){
            for(int i=0;i<nums.length;i++){
                double mx=Integer.MIN_VALUE;
                double mn=Integer.MAX_VALUE;
                int j=i+k-1;
                if(i+k>nums.length) continue;
                while(i<=j){
                    if(mx<nums[j]) mx=nums[j];
                    if(mn>nums[j]) mn=nums[j];
                    j--;
                }
                sum+=mx/mn;
            }
            k++;
        }
        return sum;
    }
}