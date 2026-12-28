
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int active = 0;
        int count = 0;
        int extraRight = -1;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            // Position is already illuminated
            if (active > 0 || i <= extraRight) {
                continue;
            }

            // Place an additional bulb at i + 1
            int pos = Math.min(n - 1, i + 1);

            count++;

            // Update its illumination range
            int left = Math.max(0, pos - 1);
            int right = Math.min(n - 1, pos + 1);

            // Extend coverage of additional bulbs
            extraRight = right;
        }

        return count;
    }
}
