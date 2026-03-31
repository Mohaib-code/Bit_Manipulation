import java.util.*;
public class bit_manipulation{
    public static void oddOrEven(int n){
        int bitmask=1;
        if((n&bitmask) == 0){
            System.out.println("EVEN");
        }
        else{
            System.out.println("Odd");
        }
    }
    public static int getIthBit(int n,int i){
        int bitmask=1<<i;
        if((n & bitmask)== 0){
            return 0;
        }
        return 1;
    }
    public static int setIthBit(int n,int i){
        int bitmask=1<<i;
        return n | bitmask;
    }
    public static int clearIthBit(int n,int i){
        int bitMask=~(1<<i);
        return n & bitMask;
    }
    public static int updateIthBit(int n,int i,int newBit){
        if(newBit==0){
            return clearIthBit(n, i);
        }
        return setIthBit(n, i);
    }
    public static int clearLastIthBits(int n,int i){
        int bitMask=(~0)<<i;
        return n & bitMask;
    }
    public static void main (String args[]){
        System.out.println(5 & 6);
        System.out.println(5 | 6);
        System.out.println(5 ^ 6);
        System.out.println(~7);
        System.out.println(6<<2);
        System.out.println(6>>2);
        oddOrEven(5);
        oddOrEven(10);
        System.out.println( getIthBit(15, 3));
        System.out.println(setIthBit(5, 1));
        System.out.println(clearIthBit(10, 1));
        System.out.println(updateIthBit(7, 1, 0));
        System.out.println(clearLastIthBits(15, 2));
    }
}