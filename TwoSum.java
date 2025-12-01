//example cp
import java.util.Scanner;
import java.util.HashMap;
import java.util.Arrays;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i=0; i<nums.length; i++){
            int complement = target - nums[i];

            if(map.containsKey(complement)){
                return  new int[] {map.get(complement), i };
            }

            map.put(nums[i], i);
        }  
        return new int[]{};
    }
}

class TwoSum{
	public static void main(String args[]){
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter size of array: ");
		int n = sc.nextInt();
		
		int[] nums = new int[n];
		System.out.println("Enter elements of array: ");
		for(int i=0; i<n; i++){
			nums[i] = sc.nextInt();
		}
		
		System.out.println("Enter target: ");		
		int target = sc.nextInt();

		Solution sol = new Solution();
		int[] result = sol.twoSum(nums, target);
		System.out.println(Arrays.toString(result));
		
		sc.close();
	}
}