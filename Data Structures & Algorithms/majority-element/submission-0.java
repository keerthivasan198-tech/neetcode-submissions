class Solution {
    public int majorityElement(int[] nums) {
        
        int first=nums[0];
        int count=0;
        int second=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if (first==nums[i]){
                count+=1;
                if(count>n/2){
            return nums[0];
        }

            }
            else{
                second=nums[i];
            }

        }
        return second;
        
    
}}