// leetcode 3842 in java 

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101]; // 1-based indexing for bulbs 1 to 100

        // Toggle each bulb's state
        for (int b : bulbs) {
            isOn[b] = !isOn[b];
        }

        // Collect bulbs that remain ON (already in ascending order)
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }

        return result;
    }
}

// soumya
