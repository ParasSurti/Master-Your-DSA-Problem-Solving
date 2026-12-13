// max sum of 3 number inside a arrays
package Leetcode;
public class SlidingWindow
{
    public static void main(String[] args)
    {
        int[] nums = {4,2,1,-9,8,4,3};
        int k = 3;

        int ans = max_subarray_sum_size_k(nums,k);
        System.out.println("SUM : " + ans);
    }
    public static int max_subarray_sum_size_k(int[] nums, int k)
    {
        int current_sum = 0;

        for (int i = 0; i < k; i++)
        {
            current_sum += nums[i];
        }

        int max_sum = current_sum;

        for (int i = k; i < nums.length; i++)
        {
            current_sum = current_sum - nums[i - k] + nums[i];
            max_sum = Math.max(max_sum,current_sum);
        }
        return max_sum;
    }
}

