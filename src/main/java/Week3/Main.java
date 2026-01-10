/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week3;

import Week3.Bits;
import Week3.Heap;


/**
 *
 * @author ubuntu
 */
public class Main {
    public static void main(String[] args){
        Bits.addJava();
        int sumaBits = Bits.addMe(0b1111, 0b1111);
        System.out.println(sumaBits);
        
        int resta = Bits.difference(100, 50);
        int multiplicacion = Bits.multiply(10, 10);
        int bitmask = Bits.comandos(1);
        System.out.println("Resta " + resta);
        System.out.println("Multiplicacion " + multiplicacion);
        
        int[] array = {1,3,4,5,6,7};
        int[] HeapMax = Heap.maxHeap(array);
        
        for(Integer e : array){
            System.out.print(e + " ");
        }
        System.out.println();
        Heap.heapSort(HeapMax);
        for(Integer e : HeapMax){
            System.out.print(e + " ");
        }

    }
}
