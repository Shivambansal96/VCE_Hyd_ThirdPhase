public class Day2 {
    public static void main(String[] args) {
        // System.out.println("DAY 2");

        // // ======= Best Time to Buy and Sell Stock (LeetCode 121) ====== //

        // int[] arr = { 7, 1, 5, 3, 6, 4 };

        // int minPrice = arr[0];
        // int maxProfit = 0;

        // for (int i = 1; i < arr.length; i++) {

        // // minPrice = Math.min();

        // if (minPrice > arr[i])
        // minPrice = arr[i];

        // int sellingPrice = arr[i] - minPrice;

        // maxProfit = Math.max(maxProfit, sellingPrice);

        // }

        // System.out.println(maxProfit);

        // // ======= Best Time to Buy and Sell Stock I (LeetCode 121) ====== //
        // // ======= Best Time to Buy and Sell Stock II (LeetCode 122) ====== //

        // int[] prices = { 7, 1, 5, 3, 6, 4 };
        // int totalProfit = 0;

        // for (int i = 1; i < prices.length; i++) {
        // if (prices[i - 1] < prices[i]) {
        // int profit = prices[i] - prices[i - 1];
        // totalProfit += profit;
        // }
        // }

        // System.out.println(totalProfit);

        // // ======= Best Time to Buy and Sell Stock II (LeetCode 122) ====== //
        // // // ======= String Compression ====== //

        // String s = "aaabcc";

        // int count = 1;
        // // String newStr = "";
        // StringBuilder newStr = new StringBuilder();

        // for (int i = 0; i < s.length(); i++) {

        //     if ((i < s.length() - 1) && (s.charAt(i) == s.charAt(i + 1)))
        //         count++;

        //     else {
        //         newStr.append(s.charAt(i));

        //         if (count > 1)
        //             newStr.append(count);

        //         count = 1;
        //     }
        // }

        // System.out.println(newStr);

        // // // ======= String Compression ====== //
        // // // ======= String Compression (LeetCode 443)====== //
        // // // ======= String Compression (LeetCode 443)====== //
        // // // ======= Make all numbers same ====== //

        int[] arr= {1, 2, 3};
        int n = arr.length;

        int med = arr[n / 2];
        int res = 0;

        for(int i = 0; i < arr.length; i++) {
            res += Math.abs(med - arr[i]);
        }

        System.out.println(res);


        // // // ======= Make all numbers same ====== //

    }
}