package TwoPointers;

import java.util.HashMap;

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
    //Better Tc:O(n) Sc:O(1)
  public static int[] BettertwoSum(int[] nums, int target) {
      HashMap<Integer, Integer> map = new HashMap<>();
      for(int i=0 ; i<nums.length; i++)
      {
          int comp = target - nums[i];
          if(map.containsKey(comp))
          {
            return new int[]{map.get(comp), i};
          }
          map.put(nums[i], i);
      }
      return new int[]{-1, -1};
  }



    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] ans = BrutetwoSum(nums,target);
        int [] ans2 = BettertwoSum(nums,target);
        System.out.println("Indoces: "+ans[0] +":"+ans[1]);
        System.out.println("Indoces: "+ans2[0] +":"+ans2[1]);

    }

}
