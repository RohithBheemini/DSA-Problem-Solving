    public static int findMaxConsecutiveOnes(int[] nums) {
       //write code here...
       int max=0;
       int cnt=0;
       for(int i=0;i<nums.length;i++){
           if(nums[i]==1){
               cnt++;
           }
           else{
               if(max<=cnt) max=cnt;
               cnt=0;
           }
       }
       if(cnt>=max) return cnt;
       return max;
       
    }
