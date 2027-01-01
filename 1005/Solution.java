// LeetCode 1005: Maximize Sum Of Array After K Negations
// https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/description/

// first approach
class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);

        int i=0, sum=0;
        while(i<nums.length && nums[i] < 0 && k>0){
            nums[i]*= -1;
            sum+=nums[i];
            i++;
            k--;
        }

        if(k>0 && k%2==1){
            if(i==0){
                sum+=nums[0]* -1;
                i++;
            }
            else if(i==nums.length || nums[i]>=nums[i-1]){
                sum-= 2*nums[i-1];
            }
            else{
                sum+=nums[i]* -1;
                i++;
            }
        }

        while(i<nums.length){
            sum+=nums[i];
            i++;
        }
        
        return sum;

    }
}


// cleaner approach
class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);

        int i=0;
        while(i<nums.length && nums[i] < 0 && k>0){
            nums[i]*= -1;
            i++;
            k--;
        }

        int sum=0, min=Integer.MAX_VALUE;
        for(i=0;i<nums.length;i++){
            sum+=nums[i];
            min=Math.min(min,nums[i]);
        }

        if(k%2==1) sum-= min*2;
        
        return sum;

    }
}