class Solution {
    public int findGCD(int[] nums) {
        int n = nums.length;
        int j =n-1;
        int smallest=nums[0];
        int largest = nums[0];
        for(int i = 1;i<=n/2;i++){
            smallest = Math.min(nums[i],smallest);
            largest = Math.max(nums[i],largest);
            smallest = Math.min(nums[j],smallest);
            largest = Math.max(nums[j],largest);
            j--;
        }
        while(largest != 0){
            int temp = largest;
            largest = smallest % largest;
            smallest = temp;
        }
        return smallest;
    }
}