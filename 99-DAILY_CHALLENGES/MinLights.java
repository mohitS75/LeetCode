// TC: O(n) | SC: O(n)
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1]; // difference array to mark coverage ranges in O(1)

        // Step 1: Record each existing light's [left, right] coverage range
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left] += 1; // coverage starts here
                diff[right + 1] -= 1; // coverage ends after right
            }
        }

        int ans = 0; // extra lights added
        int active = 0; // running prefix sum = lights covering `curr`
        int curr = 0;

        // Step 2: Sweep left to right and fill any unlit gap greedily
        while (curr < n) {
            active += diff[curr]; // update coverage at curr

            if (active == 0) {
                ans++; // place one light to cover this gap
                // Jump ahead by 3 (assuming radius 1 -> covers 3 cells), keeping prefix sum synced
                //Input: lights = [0,0,0,2,0],  Output: 1
                int target = Math.min(n, curr + 3);
                for (int k = curr + 1; k < target; k++) {
                    active += diff[k];
                }
                curr = target;
            } else {
                curr++; // already lit, move to next cell
            }
        }

        return ans;
    }
}
