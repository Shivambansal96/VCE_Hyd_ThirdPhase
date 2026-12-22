
public class Day2 {
    public static void main(String[] args) {
        // System.out.println("DAY 2");
        // ======== Fizz Buzz LeetCode 412 ======= //
        // ======== Fizz Buzz LeetCode 412 ======= //
        // ======== Remove Duplicates from Sorted Array LeetCode 26 ======= //
        // ======== Remove Duplicates from Sorted Array LeetCode 26 ======= //
        // // ======== Roman TO Integer LeetCode 13 ======= //

        // String s = "IV";

        // HashMap<Character, Integer> map = new HashMap<>();

        // map.put('I', 1);
        // map.put('V', 5);
        // map.put('X', 10);
        // map.put('L', 50);
        // map.put('C', 100);
        // map.put('D', 500);
        // map.put('M', 1000);

        // int total = 0;
        // for (int i = 0; i < s.length(); i++) {
        // int curValue = map.get(s.charAt(i)); // 5
        // // int prevValue = map.get(s.charAt(i + 1)); // 1

        // if (i < s.length() - 1 && curValue < map.get(s.charAt(i + 1)))
        // total -= curValue;
        // else
        // total += curValue;
        // }

        // System.out.println(total);

        // // ======== Roman TO Integer LeetCode 13 ======= //
        // ======== Best Time to buy and sell stock I LeetCode 121 ======= //
        // ======== Best Time to buy and sell stock I LeetCode 121 ======= //
        // ======== Best Time to buy and sell stock II LeetCode 122 ======= //
        // ======== Best Time to buy and sell stock II LeetCode 122 ======= //
        // // ======== Compressed Strings ======= //

        // String s = "aaabcccdd";
        // StringBuilder newStr = new StringBuilder();
        // int count = 1;

        // for (int i = 0; i < s.length(); i++) {
        // char ch = s.charAt(i);

        // if ((i < s.length() - 1) && (ch == s.charAt(i + 1))) {
        // count++;
        // } else {
        // newStr.append(ch);

        // if (count > 1)
        // newStr.append(count);

        // count = 1;
        // }
        // }

        // System.out.println("Compressed String = " + newStr);

        // // ======== Compressed Strings ======= //
        // // ======== Compressed Strings (Different) LeetCode 443 ======= //
        // // ======== Compressed Strings (Different) LeetCode 443 ======= //
        // // ======== Make elements Equal ======= //

        int[] arr = {1, 5, 7, 9};
        int n = arr.length;

        int m = arr[n / 2];
        int total = 0;

        for(int i = 0; i < arr.length; i++) {
            total += Math.abs(arr[i] - m);
        }

        System.out.println(total);



        // // ======== Make elements Equal ======= //
        // // ======== Make elements Equal (Different) LeetCode 453 ======= //
        // // ======== Make elements Equal (Different) LeetCode 453 ======= //
    }

}
