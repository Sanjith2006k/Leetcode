class Solution {
    public void sortColors(int[] nums) {
     int j=0;
        for(int i=0;i<nums.length;i++){
        if(nums[i]!=0){
        int t = nums[i];
        nums[i]=nums[j];
        nums[j]=t;
        j=j+1;}}
        j=0;
        for(int i=0;i<nums.length;i++){
        if(nums[i]!=1){
        int t = nums[i];
        nums[i]=nums[j];
        nums[j]=t;
        j=j+1;}}
        j=0;
        for(int i=0;i<nums.length;i++){
        if(nums[i]!=2){
        int t = nums[i];
        nums[i]=nums[j];
        nums[j]=t;
        j=j+1;}}
    }
}