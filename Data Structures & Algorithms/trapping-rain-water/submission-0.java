class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }
        int n = height.length;
        //Get max of left and right for each position
        int[] maxleft = new int[height.length];
        int[] maxright = new int[height.length];

        for (int i = 0; i < n; i++){
            if (i == 0){
                maxleft[i] = height[i];
            } else {
                maxleft[i] = Math.max(height[i], maxleft[i-1]);
            }
        }
        for (int i = n-1; i >= 0; i--){
            if (i == n-1){
                maxright[i] = height[i];
            } else {
                maxright[i] = Math.max(height[i], maxright[i+1]);
            }
        }
        int res = 0;
        for (int i = 0; i < n; i++) {
            res += Math.min(maxleft[i],maxright[i]) - height[i];
        }
        return res;
    }
}
