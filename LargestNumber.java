
public class LargestNumber {
    public static void main(String[] args) {

        int[] arr = {10, 4, 5, 100, 15};

        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        System.out.println("Largest number: " + largest);
    }
}
