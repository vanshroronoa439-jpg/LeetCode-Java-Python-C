class Solution {
    public long maxProduct(int[] nums) {
        int max=0,max2=0,j=0;
        for(j=0;j<nums.length;j++){
            if(Math.abs(nums[j])>=Math.abs(max)){
                max2=max;
                max=nums[j];
            }
            else if(Math.abs(nums[j])>Math.abs(max2) && Math.abs(nums[j])<Math.abs(max)){
                max2=nums[j];
            }
        }
        long sum= 100000L*max2*max;
        if(sum<0){
            sum *= -1;
        }
        return sum;
    }
}