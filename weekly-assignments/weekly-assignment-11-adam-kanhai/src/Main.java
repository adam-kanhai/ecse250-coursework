import java.util.Arrays;

import assignment11.MergeSort;

public class Main {

    public static void main(String[] args){
        int[] list = new int[]{3,5,7,2,8,10,1,4};
        System.out.println();
        System.out.println("\n\n**************** BEFORE SORTING ****************");
        System.out.println(Arrays.toString(list));
        System.out.println("**************** AFTER SORTING ****************");
        list = MergeSort.mergesort(list);
        System.out.println(Arrays.toString(list));
        System.out.println("***************************************");
    }
}
