package easy;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    static void main(String[] args) {
        // Test case 1
        int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;
        testTwoSum(nums1, target1, "Test 1");
        
        // Test case 2
        int[] nums2 = {3, 2, 4};
        int target2 = 6;
        testTwoSum(nums2, target2, "Test 2");
        
        // Test case 3
        int[] nums3 = {3, 3};
        int target3 = 6;
        testTwoSum(nums3, target3, "Test 3");
        
        // Performance comparison
        performanceTest();
    }
    
    private static void testTwoSum(int[] nums, int target, String testName) {
        System.out.println("\n" + testName + ":");
        System.out.println("Array: " + java.util.Arrays.toString(nums));
        System.out.println("Target: " + target);
        
        int[] result = twoSum(nums, target);
        if (result != null) {
            System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");
            System.out.println("Values: [" + nums[result[0]] + ", " + nums[result[1]] + "]");
        } else {
            System.out.println("No solution found");
        }
    }

    /**
     * Optimized Two Sum using HashMap
     * Time Complexity: O(n) - single pass through array
     * Space Complexity: O(n) - for the HashMap
     * 
     * @param nums array of integers
     * @param target target sum
     * @return array of two indices that sum to target, or null if no solution
     */
    public static int[] twoSum2(int[] nums, int target) {
        Map<Integer, Integer> numToIndex = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            // Check if complement exists in map
            if (numToIndex.containsKey(complement)) {
                return new int[]{numToIndex.get(complement), i};
            }
            
            // Store current number and its index
            numToIndex.put(nums[i], i);
        }
        
        return null; // No solution found
    }

    private static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i =0; i < nums.length; i++) {
            Integer complement = target - nums[i];
                if (map.containsKey(complement))
                    return new int [] {i, map.get(complement)};
                map.put(nums[i], i);
        }
        return null;
    }
    
    /**
     * Brute force approach for comparison
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     */
    public static int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }
    
    private static void performanceTest() {
        System.out.println("\n=== Performance Comparison ===");
        int[] largeArray = new int[10000];
        for (int i = 0; i < largeArray.length; i++) {
            largeArray[i] = i;
        }
        int target = 19997; // sum of indices 9998 and 9999
        
        // Test optimized version
        long startTime = System.nanoTime();
        int[] result1 = twoSum(largeArray, target);
        long endTime = System.nanoTime();
        long optimizedTime = endTime - startTime;
        
        System.out.println("Optimized (HashMap): " + optimizedTime + " nanoseconds");
        System.out.println("Result: " + java.util.Arrays.toString(result1));
    }
}