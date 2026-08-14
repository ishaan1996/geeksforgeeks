package org.example;

import java.util.ArrayList;
import java.util.Stack;

/*
* Given an array arr[], return the final array by repeatedly applying the
* following operation from left to right until no more operations can be
* performed.
* If two adjacent elements have opposite signs:
* * If their absolute values are different, remove both elements and insert
* * one with the greater absolute value, preserving it's sign
* * If their absolute values are equal, remove both elements without
* * inserting any new element.
* */
public class OppositeSignPairReduction {
    static void main() {
        int arr[] = new int[] {10, -5, -8, 2, -5};
        System.out.println(reducePairs(arr)); // [10]
        arr = new int[] {5, -5, -2, -10};
        System.out.println(reducePairs(arr)); // [-2, -10]
        arr = new int[] {-20, 1, 20};
        System.out.println(reducePairs(arr)); // []
    }

    private static ArrayList<Integer> reducePairs(int[] arr) {
        Stack<Integer> stk = new Stack<>();
        for(int i = 0; i< arr.length; i++) {
            int curr = arr[i];
            while(!stk.isEmpty()) {
                int top = stk.peek();
                if((top > 0 && curr < 0) || (top < 0 && curr > 0)) {
                    stk.pop();
                    if(Math.abs(curr) < Math.abs(top))
                        curr = top;
                    else if(Math.abs(curr) > Math.abs(top)) {
                        // do nothing
                    } else if(Math.abs(curr) == Math.abs(top)) {
                        curr = 0; // don't push flag
                        break;
                    }
                } else
                    break;
            }
            if(curr != 0)
                stk.push(curr);
        }
        return new ArrayList<>(stk);
    }
}
