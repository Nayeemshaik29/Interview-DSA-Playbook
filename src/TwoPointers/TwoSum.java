package TwoPointers;

public class TwoSum {

    //Brute TC:O(n2)
  public static int[] BrutetwoSum(int[] nums, int target) {
      for(int i=0 ; i<nums.length; i++)
      {
          for(int j=i+1 ; j<nums.length; j++)
          {
              if(nums[i] + nums[j] == target)
              {
                  return new int[]{i,j};
              }
          }
      }
      return new int[]{-1, -1};

  }



    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] ans = BrutetwoSum(nums,target);
        System.out.println("Indoces: "+ans[0] +":"+ans[1]);
    }

}
