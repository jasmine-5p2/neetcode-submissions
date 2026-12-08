class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        HashSet<List<Integer>>set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            int left=i+1;
            int right = nums.length-1;
            while(left<right){
                ArrayList<Integer>list = new ArrayList<>();
                if(left!=i && right!=i){
                    if(nums[left]+nums[right]+nums[i]==0){
                        list.add(nums[left]);
                        list.add(nums[right]);
                        list.add(nums[i]);
                        set.add(list);
                        left++;
                        right--;

                    }
                    else if(nums[left]+nums[right]+nums[i]>0){
                        right--;
                    }
                    
                    else if(nums[left]+nums[right]+nums[i]<0){
                        left++;
                    }
                }
            }
        }

        return new ArrayList<>(set);

        
        
    }
}
