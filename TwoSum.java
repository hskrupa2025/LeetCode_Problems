import java.util.HashMap;  // Corrected import for HashMap
import java.util.Arrays;   // Import for Arrays to use Arrays.toString()

class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        System.out.println(Arrays.toString(twoSum(nums, 9)));  // Fixed the method call, removed 'target:'
    }

    public static int[] twoSum(int[] nums, int target) {  // Added 'static' keyword for the method
        HashMap<Integer, Integer> hm = new HashMap<>();  // Corrected HashMap capitalization
        for (int i = 0; i < nums.length; i++) {
            int req_num = target - nums[i];
            if (hm.containsKey(req_num)) {  // Corrected containsKey method
                return new int[]{hm.get(req_num), i};  // Return the indices of the two numbers
            }
            hm.put(nums[i], i);  // Add the number and its index to the HashMap
        }
        return null;  // Return null if no pair is found
    }
}
