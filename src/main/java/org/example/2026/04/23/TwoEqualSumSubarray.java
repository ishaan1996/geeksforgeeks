package org.example;

public class TwoEqualSumSubarray {
    static void main() {
        int arr[] = new int[] {1, 2, 3, 4, 5, 5};
        System.out.println(canSplit(arr)); // true
        arr = new int[] {4, 3, 2, 1};
        System.out.println(canSplit(arr)); // false
    }

    private static boolean canSplit(int[] arr) {
        if(arr.length < 2)
            return false;
        int l = 0, r = arr.length - 1;
        int lSum = arr[l], rSum = arr[r];
        while(l < r) {
            if(l + 1 == r)
                break;
            else if(lSum < rSum)
                lSum += arr[++l];
            else
                rSum += arr[--r];
        }
        return (lSum == rSum);
    }
}