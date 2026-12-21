class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=0;int j=0;int k=0;
        if(nums2.length==0) return;
        int[] arr=nums1.clone();
        while(i<m && j<n){
            if(arr[i]<=nums2[j]){
                nums1[k]=arr[i];
                k++;i++;
            }
            else{
                nums1[k]=nums2[j];
                k++;j++;
            }
        }
        while(i<m){
            nums1[k]=arr[i];
            i++;k++;
        }
        while(j<n){
            nums1[k]=nums2[j];
            k++;j++;
        }
        return;
    }
}