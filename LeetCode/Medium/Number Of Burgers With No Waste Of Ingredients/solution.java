class Solution {
    public List<Integer> numOfBurgers(int tomatoSlices, int cheeseSlices) {

        int jumbo = (tomatoSlices - 2 * cheeseSlices) / 2;
        int small = cheeseSlices - jumbo;

        if (tomatoSlices % 2 != 0 || jumbo < 0 || small < 0 ||
            4 * jumbo + 2 * small != tomatoSlices) {
            return new ArrayList<>();
        }

        List<Integer> ans = new ArrayList<>();
        ans.add(jumbo);
        ans.add(small);

        return ans;
    }
}