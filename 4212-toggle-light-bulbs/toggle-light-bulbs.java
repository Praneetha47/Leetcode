class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);
            if (arr[num] == 0) {
                arr[num] = 1;
            } 
            else {
                arr[num] = 0;
            }
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (arr[i] == 1) {
                result.add(i);
            }
        }
        return result;
    }
}