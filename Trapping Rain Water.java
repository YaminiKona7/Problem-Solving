
// Input: arr[] = [3, 0, 2, 0, 4]
// Output: 7

// Explanation:
// - At index 0, height is 3 → no water.
// - At index 1, height is 0 → 3 units of water.
// - At index 2, height is 2 → 1 unit of water.
// - At index 3, height is 0 → 3 units of water.
// - At index 4, height is 4 → no water.
// Total trapped water = 3 + 1 + 3 = 7 units.

// Prefix suffix array O(N) O(N)

class Solution {
    public int maxWater(int arr[]) {

        int n = arr.length;

        int prefix[] = new int[n];
        int suffix[] = new int[n];

        // Build prefix maximum array
        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = Math.max(prefix[i - 1], arr[i]);
        }

        // Build suffix maximum array
        suffix[n - 1] = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = Math.max(suffix[i + 1], arr[i]);
        }

        // Calculate trapped water
        int total = 0;

        for (int i = 0; i < n; i++) {
            int water = Math.min(prefix[i], suffix[i]) - arr[i];
            total += water;
        }

        return total;
    }
}

                       
// Two pointer approach O(n) O(1)
                        
class Solution {
    public int maxWater(int arr[]) {
        int left = 0;
        int right = arr.length-1;
        int lmax=0, rmax=0;
        int total = 0;

        while(left<right){

            if(arr[left] <= arr[right]){
                if(lmax > arr[left]){
                    total += lmax - arr[left];
                }
                else{
                    lmax = arr[left];
                }
                left +=1;
            }
            else{
                if(rmax > arr[right]){
                    total += rmax-arr[right];
                }
                else{
                    rmax = arr[right];
                }
                right -= 1;
            }
        }
        return total;
    }
}
