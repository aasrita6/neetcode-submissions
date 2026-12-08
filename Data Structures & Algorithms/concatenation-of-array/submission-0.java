class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int ans[]=new int[nums.length*2];
        for(int i=0; i<=nums.length-1;i++){
            ans[i]=ans[i+n]=nums[i];
        }
        return ans;
    }
}