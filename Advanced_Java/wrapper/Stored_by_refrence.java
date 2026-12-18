import java.util.Arrays;
class Stored_by_refrence
{
    public static void main(String[] args) {
        
        int[] arr1 = {1, 2, 3};
        int[] arr2 = arr1; // Copies the memory reference, not the array
        arr2[0] = 99;

        System.out.println("arr1 = " + Arrays.toString(arr1)); // [99, 2, 3]
        System.out.println("arr2 = " + Arrays.toString(arr2));
    }
}