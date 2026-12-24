package com.ds.algo.concepts.ask_questions.programming;

import java.util.*;

public class RemoveContinuesRepeatedElement {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2};
        int[] result = removeContinuesRepeatedElement_twoPointer(arr);
        for (int num : result) {
            System.out.print(num + " ");
        }
        String[] stringArray = new String[]{"tom", "jerry", "tom", "mouse", "tom", "tom", "mouse"};
        removeContinuesRepeatedElement(stringArray);
    }

    /*    String[] arr = {"tom", "jerry", "tom", "mouse", "tom", "tom", "mouse"};

        Step1
        result arr = {"tom", "jerry", "tom", "mouse", "mouse"};

        step2
        result arr = {"tom", "jerry", "tom"};*/
    private static void removeContinuesRepeatedElement(String[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }
        int i =0;
        int top = -1;

        while(i< arr.length){
            if(top >=0 && arr[top].equals(arr[i])){
                String duplicateVal = arr[top];
                top--; // Pop the matching element

                // Skip all consecutive occurrences of duplicateVal
                while (i < arr.length && arr[i].equals(duplicateVal)) {
                    i++;
                }
            } else {
                arr[++top] = arr[i++]; // Push onto the stack
            }
        }

        System.out.println("Result after removing continues repeated elements: ");
        while(top >= 0){
            System.out.print(arr[top--] + " ");
        }
    }

    private static int[] removeContinuesRepeatedElement(int[] arr) {
        if (arr.length == 0) {
            return new int[0];
        }
        List<Integer> result = new LinkedList<>();
        for (int i = 0; i < arr.length; i++) {
            if (!result.isEmpty() && Objects.equals(result.get(result.size() - 1), arr[i])) {
                for (int j = i + 1; j < arr.length && Objects.equals(result.get(result.size() - 1), arr[j]); j++) {
                    i++;
                }
                result.remove(result.size() - 1);
            } else {
                result.add(arr[i]);
            }
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    private static int[] removeContinuesRepeatedElement_twoPointer(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }

        int top = -1; // Acts as the stack pointer
        int i = 0;

        while (i < arr.length) {
            if (top >= 0 && arr[top] == arr[i]) {
                int duplicateVal = arr[top];
                top--; // Pop the matching element

                // Skip all consecutive occurrences of duplicateVal
                while (i < arr.length && arr[i] == duplicateVal) {
                    i++;
                }
            } else {
                arr[++top] = arr[i++]; // Push onto the stack
            }
        }

        return Arrays.copyOf(arr, top + 1);
    }
}
