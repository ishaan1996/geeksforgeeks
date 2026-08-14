package org.example;
public class BuildingsWithSunlight {
    static void main() {
        int arr[] = new int[] {6, 2, 8, 4, 11, 13};
        System.out.println(visibleBuildings(arr)); // 4
        arr = new int[] {2, 5, 1, 8, 3};
        System.out.println(visibleBuildings(arr)); // 3
        arr = new int[] {3, 3, 3, 1};
        System.out.println(visibleBuildings(arr)); // 3
    }

    private static int visibleBuildings(int[] arr) {
        int count = 0;
        int maxTillNow = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] >= maxTillNow) {
                count++;
                maxTillNow = arr[i];
            }
        }
        return count;
    }

}