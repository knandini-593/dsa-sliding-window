
import java.util.*;

public class FirstNegative {
    public static void main(String[] args) {

        int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < k; i++) {
            if (arr[i] < 0) {
                q.add(i);
            }
        }

        for (int i = k; i <= arr.length; i++) {

            if (q.isEmpty()) {
                System.out.print("0 ");
            } else {
                System.out.print(arr[q.peek()] + " ");
            }

            if (i == arr.length) {
                break;
            }

            while (!q.isEmpty() && q.peek() <= i - k) {
                q.poll();
            }

            if (arr[i] < 0) {
                q.add(i);
            }
        }
    }
}
