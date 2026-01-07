package advancedjava;

public class Binarysearch {
    public static void main(String[] args) {

        int[] a = {1,2,3,4,5,6,7,8,9,10};
        int target = 2;

        int low = 0;
        int high = a.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (a[mid] == target) {
                System.out.println("Target found at index: " + mid);
                return;
            } else if (target < a[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        System.out.println("Target not found");
    }
}

