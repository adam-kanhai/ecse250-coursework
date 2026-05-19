package assignment11;
public class MergeSort {

    public static int[] mergesort(int[] list) {
        if (list.length <= 1) {
            return list;
        }

        int mid = list.length / 2;
        int[] left  = new int[mid];
        int[] right = new int[list.length - mid];
        for (int i = 0; i < left.length; i++) {
            left[i] = list[i];
        }
        for (int i = 0; i < right.length; i++) {
            right[i] = list[mid + i];
        }

        return merge(mergesort(left), mergesort(right));
    }

    static int[] merge(int[] list1, int[] list2) {
        int[] merged = new int[list1.length + list2.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < list1.length && j < list2.length) {
            if (list1[i] <= list2[j]) {
                merged[k] = list1[i];
                i++;
            } else {
                merged[k] = list2[j];
                j++;
            }
            k++;
        }
        while (i < list1.length) {
            merged[k] = list1[i];
            i++;
            k++;
        }
        while (j < list2.length) {
            merged[k] = list2[j];
            j++;
            k++;
        }
        return merged;
    }
}