/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week3;

import Week3.Bits;

/**
 *
 * @author ubuntu
 */
public class Heap {
    
    static public int[] maxHeap(int[] array) {
        int heapLen = array.length;

        for (int i = heapLen / 2 - 1; i >= 0; i--) {
            int actual = i;

            while (true) {
                int left = 2 * actual + 1;
                int rigth = 2 * actual + 2;
                int largest = actual;

                if (left < heapLen && array[left] > array[largest]) {
                    largest = left;
                }

                if (rigth < heapLen && array[rigth] > array[largest]) {
                    largest = rigth;
                }


                if (largest == actual) {
                    break;
                }
                int swap = array[actual];
                array[actual] = array[largest];
                array[largest] = swap;
                actual = largest;
            }
        }
        return array;
    }
    

    
}
