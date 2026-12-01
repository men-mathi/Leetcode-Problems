class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        int case1=robbing(nums,0,n-2);
        int case2=robbing(nums,1,n-1);
        return Math.max(case1,case2);
    }
    public static int robbing(int nums[],int start,int end){
        int a=0;
        int b=0;
        for(int i=start;i<=end;i++){
            int c=Math.max(nums[i]+a,b);
            a=b;
            b=c;
        }
        return b;
    }
}