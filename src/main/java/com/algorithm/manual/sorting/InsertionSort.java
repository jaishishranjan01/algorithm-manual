package com.algorithm.manual.sorting;

public class InsertionSort {
    public int[] sortAsc(int[] arr) {
        for (int i = 1 ; i < arr.length; i++) {
            int prev = i;
            while( prev > 0 && arr[prev] > arr[prev-1]){
                int swap = arr[prev];
                arr[prev] = arr[prev - 1];
                arr[prev - 1] = swap;
                prev--;
            }
        }
        return arr;
    }
}
