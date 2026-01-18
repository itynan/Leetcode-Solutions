package easy;

import leetcode75.TwoStringsSolution3;
//#1480
import java.util.Arrays;

public class RunningSum {
//already optimal solution - O(1) space complexity
    public int[] runningSum(int[] nums) {
        for(int i = 1; i < nums.length; i++){
            nums[i] += nums[i-1];
        }
        return nums;
    }
    //recursive method here adds extra frame to call stack so space complexity increases from O(1) to O(n)
    public int[] runningSumRec(int[] nums, int i){
        if(i >= nums.length){
            return nums;
        }
        nums[i] += nums[i-1];

            return runningSumRec(nums, i+1);

    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        System.out.println(Arrays.toString(new RunningSum().runningSum(arr)));
        int[] arr2 = {1,2,3,4};
        System.out.println(Arrays.toString(new RunningSum().runningSumRec(arr2,1)));
    }
}
