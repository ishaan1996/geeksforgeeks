package org.example;

import java.util.ArrayList;

import org.junit.Assert;

public class SubsetSumOfGeneratedSequence {
    static void main() {
        int[] arr = new int[] {1, 2, 4, 2};
        System.out.println(isPossible(arr, 1, 7));
        Assert.assertEquals(isPossible(arr, 1, 7), true);
        arr = new int[] {51,88};
        System.out.println(isPossible(arr, 100, 500));
        Assert.assertEquals(isPossible(arr, 100, 500), false);
    }
    static boolean isPossible(int[] arr, int s, int x) {
        ArrayList<Long> seq = new ArrayList<>();
        seq.add((long) s);
        long prefixSum = s;
        for(int i = 0; i < arr.length; i++) {
            long curr = prefixSum + arr[i];
            seq.add(curr);
            prefixSum = prefixSum + curr;
        }
        long target = x;
        for(int i = seq.size() - 1; i >= 0; i--) {
            if(seq.get(i) <= target)
                target = target - seq.get(i);
        }
        return target == 0;
    }
}