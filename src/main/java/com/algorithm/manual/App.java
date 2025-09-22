package com.algorithm.manual;

import com.algorithm.manual.sorting.InsertionSort;

import java.util.Arrays;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        InsertionSort ins = new InsertionSort();
        int [] nums = {10,2,3,1,4,5,6,7};
        ins.sortAsc(nums);
        System.out.println( "Sorted using insertion sort" + Arrays.toString(nums));
    }
}
