public class task5 {
    public static void main(String[] args) {
    // find the smallest number in the array
    int[] arr = {5, 2, 9, 1, 5};
    int min = arr[0];
    for (int i = 1; i < arr.length; i++) {
        if (arr[i] < min) {
            min = arr[i];
        }   }
    }}