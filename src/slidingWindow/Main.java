package slidingWindow;

public class Main {
    static void main() {
        int[] arr = new int[]{2, 5, 1, 7, 10};

        System.out.println(lengthLongestSubArrayBrute(arr, 14));
    }


    //find the length of longest sub arrays with sum <=k (brute)
    public static int lengthLongestSubArrayBrute(int[] arr, int k) {
        int maxLength = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length - 1; i++) {
            int sum = 0;

            for (int j = i; j < arr.length - 1; j++) {
                sum += arr[j];

                if (sum <= k) {
                    maxLength = Math.max(maxLength, j - i + 1);
                } else {
                    break;
                }
            }
        }

        return maxLength;
    }


}


