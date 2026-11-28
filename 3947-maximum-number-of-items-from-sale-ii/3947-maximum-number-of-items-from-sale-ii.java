class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] countFactor = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;
        int maxFactor = 0;
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            countFactor[factor]++;
            minPrice = Math.min(minPrice, price);
            maxFactor = Math.max(maxFactor, factor);
        }
        int[] gain = new int[maxFactor + 1];
        for (int factor = 1; factor <= maxFactor; factor++) {
            for (int j = factor; j <= maxFactor; j += factor) {
                gain[factor] += countFactor[j];
            }
            gain[factor]--;
        }
        List<int[]> boosted = new ArrayList<>();
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            if (gain[factor] > 0 && price <= 2L * minPrice) {
                boosted.add(new int[]{price, gain[factor]});
            }
        }
        boosted.sort((a, b) -> Integer.compare(a[0], b[0]));
        long ans = 0;
        long remainingBudget = budget;
        for (int[] item : boosted) {
            int price = item[0];
            int available = item[1];
            long count = Math.min(available, remainingBudget / price);
            ans += count * 2;
            remainingBudget -= count * price;
        }
        ans += remainingBudget / minPrice;
        return (int) ans;
    }
}