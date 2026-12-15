
public class MinimumAverage {
    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int minSum = sum;

        for (int i = k; i < arr.length; i++) {
            sum = sum - arr[i - k];
            sum = sum + arr[i];

            minSum = Math.min(minSum, sum);
        }

        double average = (double) minSum / k;

        System.out.println("Minimum Average: " + average);
    }
}
