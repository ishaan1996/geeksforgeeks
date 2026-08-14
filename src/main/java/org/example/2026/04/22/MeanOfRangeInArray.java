package org.example;

import java.util.ArrayList;

public class MeanOfRangeInArray {
    static void main() {
        int arr[] = new int[] {1, 2, 3, 4, 5};
        int queries[][] = new int[][] {{0,2}, {1,3}, {0,4}};
        System.out.println(findMean(arr, queries)); // 2, 3, 3
        arr = new int[] {6, 7, 8, 10};
        queries = new int[][] {{0,3}, {1,2}};
        System.out.println(findMean(arr, queries)); // 7, 7
    }

    private static ArrayList<Integer> findMean(int[] arr, int[][] queries) {
        int prefixSum[] = new int[arr.length+1];
        prefixSum[0] = 0;
        for(int i = 0; i < arr.length; i++) {
            prefixSum[i + 1] = prefixSum[i] + arr[i];
        }
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = 0; i < queries.length; i++) {
            if(queries[i].length != 2)
                res.add(-1);
            else {
                int l = queries[i][0];
                int r = queries[i][1];
                int avg = (prefixSum[r + 1] - prefixSum[l])/(r + 1 - l);
                res.add(avg);
            }
        }
        return res;
    }
}