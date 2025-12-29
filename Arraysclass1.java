import java.util.Arrays;
public class Arraysclass1 {
    public static void main(Stringexample args[])
    {
        int arr1[]={19,65,2,45,12,4,3,90};
        int arr2[]={19,65,2,45,12,4,3,90};
        for(int a:arr1)
        {
            System.out.print(a+" ");
        }
        System.out.println();
        //String s=Arrays.toString(arr1);
        //convert array into String
        System.out.println(Arrays.toString(arr1));
        //sorting of array
        Arrays.sort(arr1);
        System.out.println(Arrays.toString(arr1));
        //sorting array with start and end index
        Arrays.sort(arr1,0,5);
        System.out.println(Arrays.toString(arr1));
        //fill array with particular array
        Arrays.fill(arr1,7);
        System.out.println(Arrays.toString(arr1));
        //create a copy of array
        int newArray[]=Arrays.copyOf(arr1,10);
        System.out.println(Arrays.toString(newArray));
        //to search a particular array
        System.out.println(Arrays.binarySearch(arr1,2));
        //equal or not
        System.out.println(Arrays.equals(arr1,arr2));


    }
}
