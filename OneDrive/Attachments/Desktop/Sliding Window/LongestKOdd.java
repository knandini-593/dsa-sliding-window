
public class LongestKOdd {
    public static void main(String[] args) {

        int[] arr = {2, 1, 3, 4, 5, 6, 7, 8};
        int k = 2;

        int left = 0;
        int odd = 0;
        int maxLength = 0;

        for (int right = 0; right < arr.length; right++) {

            if (arr[right] % 2 != 0) {
                odd++;
            }

            while (odd > k) {

                if (arr[left] % 2 != 0) {
                    odd--;
                }

                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        System.out.println("Longest length: " + maxLength);
    }
}
