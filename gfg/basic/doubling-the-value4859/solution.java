class Solution {
    public int solve(int b, List<Integer> arr) {
        // code here
        int num=b;
        for(int i=0;i<arr.size();i++){
            if(arr.get(i)==num){
                num=2*num;
            }
        }
        return num;
    }
}