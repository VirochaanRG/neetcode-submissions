class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // 2 pointer solution
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            int a = nums[i];
            if(a > 0) break;
            if (i > 0 && a == nums[i - 1]) continue;
            int l = i+1;
            int r = n - 1;
            while(l < r){
                int sum = a + nums[l] + nums[r];
                if (sum > 0){
                    r--;
                }   else if (sum < 0) {
                    l ++;
                } else {
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                    // Skips duplicates
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
                }
            }
        } 
        return res;
    }
}

