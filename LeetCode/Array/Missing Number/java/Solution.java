class Solution {
    public int missingNumber(int[] nums) {
       int n=nums.length;
        int as=0;
        int es=n*(n+1)/2;
      for(int i=0;i<n;i++){
        as+=nums[i];
      }
      
       return es-as;
    }
}