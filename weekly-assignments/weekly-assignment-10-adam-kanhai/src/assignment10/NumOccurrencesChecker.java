package assignment10;

public class NumOccurrencesChecker {

    // returns True if the list contains exactly k occurrences of n. Assume the list is sorted according to ascending order. Your program must run in O(logn).
    public boolean numOccursKTimes(int[] list, int n, int k) {
        int left = findFirstIndex(list, n);
        if (left == -1) {
            return k == 0;
        }
        int right = findLastIndex(list, n);
        int count = right - left + 1;
        return count == k;
    }
    private int findFirstIndex(int[] list, int n){
        int left = 0;
        int right = list.length -1;
        int result = -1;
        while (left <= right){
            int mid = (left+right)/2;
            if (list[mid] == n){
                result = mid;
                right = mid - 1;
            }
            else if (list[mid] < n){
               left = mid + 1;
            }
            else {
                right = mid - 1;
            }

        }
        return result;
    }

    private int findLastIndex(int[] list, int n){
        int left = 0;
        int right = list.length -1;
        int result = -1;
        while (left <= right){
            int mid = (left+right)/2;
            if (list[mid] == n){
                result = mid;
                left = mid + 1;
            }
            else if (list[mid] < n){
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }

        }
        return result;
    }
}
