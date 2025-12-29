import java.util.Arrays;
public class DeepString {
    public static void main(String args[])
    {
        int arr1[][]={{1,2,3},{4,5,6}};
        int arr2[][]={{1,2,3},{3,5,6}};
        //convert 2d array to String
        System.out.println(Arrays.deepToString(arr1));
        //check 2d array equality
        System.out.println(Arrays.deepEquals(arr1,arr2));
    }
}

