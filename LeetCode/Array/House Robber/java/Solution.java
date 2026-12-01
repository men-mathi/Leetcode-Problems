class Solution {
    public int rob(int[] arr) {
        int a=0;
        int b=0;
        for(int n:arr){
            int c=Math.max(n+a,b);
            a=b;
            b=c;
        }
        return b;
      
    }
}