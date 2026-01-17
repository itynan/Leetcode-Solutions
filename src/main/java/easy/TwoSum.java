package easy;

import java.util.Arrays;

class Solution {
    public static int[] loopIter(int[] nums, int target,int start,int end){
        for(int i = 0, j = end; j >= 0; j--) {
            System.out.println("i=" + i + " j=" + j);
            if (nums[j] + nums[i] == target) {
                System.out.println("equaled target");
                return new int[]{i, j};
            }
        return new int[]{-1};
        }
        return null;
    }

    public static int[] twoSum(int[] nums, int target) {
        int len = nums.length - 1;
        int start = 0;
        while(start < len){

          if((loopIter(nums, target, start, len))==null) {
              start++;
              loopIter(nums, target, start, len);
          }

        }
        return null;
    }

    public static void main(String[] args) {
       System.out.print(Arrays.toString(twoSum(new int[]{ 11, 7, 2, 15}, 9)));
    }
}