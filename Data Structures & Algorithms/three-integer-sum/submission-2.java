class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> uniqueTriplets = new HashSet<>();
        Arrays.sort(nums);
        for ( int mid = 1; mid < nums.length; mid++) {
            int start = 0;
            int end = nums.length-1;

            while ( start < mid  && end > mid ) {
                int sum = nums[start] + nums[mid] + nums[end];
                if ( sum == 0 ) {
                    uniqueTriplets.add(List.of(nums[start], nums[mid], nums[end]));
                    start++;
                    end--;
                }
                else if ( sum > 0 ) {
                    end--;
                }
                else {
                    start++;
                }
            }
        }

        return new ArrayList<>(uniqueTriplets);
        
    }
}
