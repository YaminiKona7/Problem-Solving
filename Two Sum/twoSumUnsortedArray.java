// Given an array arr[] and an integer target, return a pair of elements
// whose sum equals target. An element cannot be used twice unless it
// appears multiple times in the array.

import java.util.HashSet;

class Solution {
    public int[] twoSumUnsortedArray(int[] arr, int target) {

        HashSet<Integer> set = new HashSet<>(); // Stores previously visited elements

        for (int num : arr) { // Traverse each element in the array

            int complement = target - num; // Calculate the required second element

            if (set.contains(complement)) { // Check if the required element exists

                return new int[]{complement, num}; // Return the pair
            }

            set.add(num); // Store the current element for future checking
        }

        return new int[]{}; // Return empty array if no pair exists
    }
}
