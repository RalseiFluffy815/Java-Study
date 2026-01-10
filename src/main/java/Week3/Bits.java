/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Week3;

/**
 *
 * @author ubuntu
 */
public class Bits {
    static byte a = 0b00110110;
    static byte b = (byte) 0b11110101;
    
    static public void addJava(){
        System.out.println(Integer.toString(Bits.a & Bits.b, 2));
    }
    
    static public int addMe(int a, int b){
        int acarreo;
        while(b != 0){
            acarreo = a & b;
            
            a = a ^ b;
            
            b = acarreo << 1;
            
        }
        return a;
    }
    
    static public int difference(int a, int b){
        int prestamo;
        while(b != 0){
            prestamo = ~a & b;
            a = a ^ b;
            b = prestamo << 1;
        }
        return a;
    }
    
    static public int multiply(int a, int b){
        int total = 0;
        
        while(b != 0){
            if((b & 1) != 0){
                total = Bits.addMe(a, total);
            }
            
            a = a << 1;
            b = b >> 1;
        }
        return total;
    }
    
    static public int comandos(int comando){
        int bitmask = 0;
        bitmask = 1 << comando;
        switch(bitmask){
            case 0b0001:
                System.out.println("Encendido");
                break;
                
            case 0b0010:
                System.out.println("Stanby");
                break;
                
            case 0b0100:
                System.out.println("Stanby");
                break;
                
            case 0b1000:
                System.out.println("Requiere mantenimiento");
                break;
        }
        return bitmask;
    }
}
